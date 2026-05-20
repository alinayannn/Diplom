package com.com.map.fragments.checker;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.com.map.R;
import com.com.map.model.dto.DTORegistration;
import com.com.map.model.UserSessionManager;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class CheckerFragment extends Fragment {
    private DatabaseReference targetRef;
    private TextView crashInformation;
    private ImageView warningImage, duaImage;
    private String friendId = null;
    private ValueEventListener currentListener;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_checker, container, false);
        crashInformation = v.findViewById(R.id.textView);
        warningImage = v.findViewById(R.id.imageView);
        duaImage = v.findViewById(R.id.imageView17);

        if (getArguments() != null && getArguments().containsKey("target_friend_id")) {
            friendId = getArguments().getString("target_friend_id");
        }

        if (friendId != null) {
            targetRef = FirebaseDatabase.getInstance().getReference("users").child(friendId);
        } else {
            DTORegistration currentUser = UserSessionManager.getInstance().getUser();
            if (currentUser != null && currentUser.getuId() != null) {
                targetRef = FirebaseDatabase.getInstance().getReference("users").child(currentUser.getuId());
            }
        }

        if (targetRef != null) {
            listenForChanges();
        } else {
            crashInformation.setText("Маалыматтар жеткиликсиз");
        }

        return v;
    }

    private void listenForChanges() {
        currentListener = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (!snapshot.exists() || !isAdded()) return;

                try {
                    Object severityObj = snapshot.child("crash_severity").getValue();
                    long severity = 0;
                    if (severityObj instanceof Long) severity = (Long) severityObj;
                    else if (severityObj instanceof Integer) severity = (Integer) severityObj;

                    String nameFromDb = snapshot.child("name").getValue(String.class);

                    if (severity > 70) {
                        warningImage.setVisibility(View.VISIBLE);
                        duaImage.setVisibility(View.GONE);

                        if (friendId != null) {
                            crashInformation.setText("Көңүл буруңуз! досуңузда " + nameFromDb + " авария!");
                        } else {
                            crashInformation.setText("Көңүл буруңуз! Сизде кырсык катталды!");
                        }

                        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(() -> {
                            if (isAdded()) {
                                VictimFragment victimFragment = new VictimFragment();
                                Bundle args = new Bundle();
                                args.putString("victim_id", friendId != null ? friendId : snapshot.getKey());
                                victimFragment.setArguments(args);

                                getParentFragmentManager().beginTransaction()
                                        .replace(R.id.fragment_container, victimFragment)
                                        .addToBackStack(null)
                                        .commit();
                            }
                        }, 2000);

                    } else {
                        warningImage.setVisibility(View.GONE);
                        duaImage.setVisibility(View.VISIBLE);
                        if (friendId != null) {
                            crashInformation.setTextSize(26f);
                            crashInformation.setText("Досуңузда" + nameFromDb + " баары жакшы");
                        } else {
                            crashInformation.setTextSize(34f);
                            crashInformation.setText("Сизде баары жакшы. Ак жол!");
                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        };
        targetRef.addValueEventListener(currentListener);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (targetRef != null && currentListener != null) {
            targetRef.removeEventListener(currentListener);
        }
    }
}