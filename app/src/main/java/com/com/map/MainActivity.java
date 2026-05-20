package com.com.map;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.cardview.widget.CardView;

import com.com.map.fragments.checker.CheckerFragment;
import com.com.map.fragments.GeneralMap;
import com.com.map.fragments.ProfileFragment;
import com.com.map.model.UserSessionManager;
import com.com.map.model.dto.DTORegistration;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {

    private ImageView login, checker, profile, map, minimaze;
    private CardView cardView;
    private DatabaseReference friendsRef;
    private ValueEventListener crashListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        login = findViewById(R.id.imageView6);
        profile = findViewById(R.id.imageView7);
        checker = findViewById(R.id.imageView9);
        map = findViewById(R.id.mapWorld);
        minimaze = findViewById(R.id.minimaze);
        cardView = findViewById(R.id.searchCard);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new GeneralMap())
                    .commit();
        }

        startFriendsCrashMonitoring();

        setupClickListeners();

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
                    getSupportFragmentManager().popBackStack();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    private void startFriendsCrashMonitoring() {
        DTORegistration currentUser = UserSessionManager.getInstance().getUser();
        if (currentUser == null) return;
        DatabaseReference myFriendsListRef = FirebaseDatabase.getInstance().getReference("users")
                .child(currentUser.getuId())
                .child("friends_details");

        myFriendsListRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot friendSnapshot : snapshot.getChildren()) {
                    String friendId = friendSnapshot.getKey();
                    if (friendId == null) continue;
                    DatabaseReference realFriendProfileRef = FirebaseDatabase.getInstance().getReference("users")
                            .child(friendId);

                    realFriendProfileRef.addValueEventListener(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot userSnapshot) {
                            Boolean isCrashCandidate = userSnapshot.child("crash_candidate").getValue(Boolean.class);

                             Object severityObj = userSnapshot.child("crash_severity").getValue();
                            int crashSeverity = 0;
                            if (severityObj instanceof Long) {
                                crashSeverity = ((Long) severityObj).intValue();
                            } else if (severityObj instanceof Integer) {
                                crashSeverity = (Integer) severityObj;
                            }

                            String friendName = userSnapshot.child("name").getValue(String.class);

                            if (isCrashCandidate != null && isCrashCandidate && crashSeverity > 70) {
                                openCheckerFragment(friendId, friendName);
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {}
                    });
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    private void openCheckerFragment(String friendId, String friendName) {
        if (!(getSupportFragmentManager().findFragmentById(R.id.fragment_container) instanceof CheckerFragment)) {

            Toast.makeText(this, "КӨҢҮЛ БУРУҢУЗ! ДОСУҢУЗДА " + friendName + " КЫРСЫК БОЛУШУ МҮМКҮН!", Toast.LENGTH_LONG).show();

            Bundle args = new Bundle();
            args.putString("target_friend_id", friendId);

            CheckerFragment checkerFragment = new CheckerFragment();
            checkerFragment.setArguments(args);

            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, checkerFragment)
                    .addToBackStack(null)
                    .commit();
        }
    }

    private void setupClickListeners() {
        map.setOnClickListener(v -> getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, new GeneralMap()).addToBackStack(null).commit());

        login.setOnClickListener(v -> startActivity(new Intent(this, RegistrationActivity.class)));

        checker.setOnClickListener(v -> getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, new CheckerFragment()).addToBackStack(null).commit());

        profile.setOnClickListener(v -> getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, new ProfileFragment()).addToBackStack(null).commit());

        minimaze.setOnClickListener(v -> {
            if (cardView.getVisibility() == View.VISIBLE) {
                cardView.setVisibility(View.INVISIBLE);
                minimaze.setImageResource(R.drawable.baseline_add_24);
            } else {
                cardView.setVisibility(View.VISIBLE);
                minimaze.setImageResource(R.drawable.baseline_minimize_24);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (friendsRef != null && crashListener != null) {
            friendsRef.removeEventListener(crashListener);
        }
    }
}