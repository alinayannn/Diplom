package com.com.map.fragments.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.com.map.R;
import com.com.map.model.UserSessionManager;
import com.com.map.model.dto.DTOFriends;
import com.com.map.model.dto.DTORegistration;
import com.com.map.service.FriendAdapter;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class AboutFriendsFragment extends Fragment {

    private Button addFriendButton, backButton;
    private RecyclerView recyclerView;
    private FriendAdapter adapter;
    private List<DTOFriends> friendsList;
    private DatabaseReference databaseReference;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.profile_page_about_frends, container, false);

        addFriendButton = view.findViewById(R.id.button);
        backButton = view.findViewById(R.id.button3);
        recyclerView = view.findViewById(R.id.recyclerFriends);

        friendsList = new ArrayList<>();
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new FriendAdapter(getContext(), friendsList);
        recyclerView.setAdapter(adapter);

        DTORegistration currentUser = UserSessionManager.getInstance().getUser();
        if (currentUser != null && currentUser.getuId() != null) {
            loadFriendsFromFirebase(currentUser.getuId());
        }

        backButton.setOnClickListener(v -> getParentFragmentManager().popBackStack());

        addFriendButton.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new AddFriendsFragment())
                    .addToBackStack(null)
                    .commit();
        });

        enableSwipe();
        return view;
    }

    private void loadFriendsFromFirebase(String userId) {
        databaseReference = FirebaseDatabase.getInstance().getReference("users")
                .child(userId)
                .child("friends_details");

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                friendsList.clear();
                for (DataSnapshot friendSnapshot : snapshot.getChildren()) {
                    DTOFriends friend = friendSnapshot.getValue(DTOFriends.class);
                    if (friend != null) {
                        friendsList.add(friend);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), "Жүктөө катасы: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void enableSwipe() {
        ItemTouchHelper.SimpleCallback callback = new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView rv, @NonNull RecyclerView.ViewHolder vh, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getBindingAdapterPosition();
                DTOFriends friend = friendsList.get(position);

                if (direction == ItemTouchHelper.LEFT) {
                    showDeleteDialog(friend, position);
                } else {
                    openEditFriend(friend);
                    adapter.notifyItemChanged(position);
                }
            }
        };

        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(callback);
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    private void showDeleteDialog(DTOFriends friend, int position) {
        new AlertDialog.Builder(getContext())
                .setTitle("Досту өчүрүү")
                .setMessage("Сиз чын эле өчүргүңүз келеби " + friend.getName() + "?")
                .setPositiveButton("Өчүрүү", (dialog, which) -> {
                    deleteFriendFromFirebase(friend.getuId());
                })
                .setNegativeButton("Баш тартуу", (dialog, which) -> {
                    adapter.notifyItemChanged(position); // Возвращаем элемент на место
                })
                .setOnCancelListener(dialog -> adapter.notifyItemChanged(position))
                .show();
    }

    private void deleteFriendFromFirebase(String friendId) {
        String currentUserId = UserSessionManager.getInstance().getUser().getuId();
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("users")
                .child(currentUserId)
                .child("friends_details")
                .child(friendId);

        ref.removeValue().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(getContext(), "Дос ийгиликтүү өчүрүлдү!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openEditFriend(DTOFriends friend) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("friend_data", friend);
        bundle.putBoolean("is_edit_mode", true);

        AddFriendsFragment fragment = new AddFriendsFragment();
        fragment.setArguments(bundle);

        getParentFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}