package com.com.map.fragments.profile;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.com.map.R;
import com.com.map.model.UserSessionManager;
import com.com.map.model.dto.DTOFriends;
import com.com.map.model.dto.DTORegistration;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class AddFriendsFragment extends Fragment {

    private EditText etName, etFullName, etMarkCar, etNumberCar, etStatus, etPhone, etEmail;
    private Button btnSave, btnBack;
    private DatabaseReference userRef;
    private String editFriendId = null;
    private boolean isUserFoundFromDb = false;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.profile_page_about_frends_add_page, container, false);

        etName = v.findViewById(R.id.edit_question1for_freands);
        etFullName = v.findViewById(R.id.edit_question2for_freands);
        etMarkCar = v.findViewById(R.id.edit_question3for_freands);
        etNumberCar = v.findViewById(R.id.edit_question4for_freands);
        etStatus = v.findViewById(R.id.edit_question5for_freands);
        etPhone = v.findViewById(R.id.edit_question6for_freands);

        etEmail = v.findViewById(R.id.emailFriend);

        btnSave = v.findViewById(R.id.button);
        btnBack = v.findViewById(R.id.button3);

        DTORegistration currentUser = UserSessionManager.getInstance().getUser();
        if (currentUser != null) {
            userRef = FirebaseDatabase.getInstance().getReference("users")
                    .child(currentUser.getuId())
                    .child("friends_details");
        }

        // Слушатель для автоматического поиска при вводе
        setupAutoSearch();

        if (getArguments() != null && getArguments().containsKey("friend_data")) {
            DTOFriends friend = (DTOFriends) getArguments().getSerializable("friend_data");
            if (friend != null) {
                fillFieldsForEdit(friend);
            }
        }

        btnBack.setOnClickListener(view -> getParentFragmentManager().popBackStack());
        btnSave.setOnClickListener(view -> saveFriendToFirebase());

        return v;
    }

    private void setupAutoSearch() {
        etEmail.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                String input = s.toString().trim();
                if (!input.isEmpty()) {
                    searchUserInDatabase(input);
                } else {
                    resetSearchState();
                }
            }
        });
    }

    private void searchUserInDatabase(String email) {
        DatabaseReference allUsersRef = FirebaseDatabase.getInstance().getReference("users");
        Query query = allUsersRef.orderByChild("email").equalTo(email);

        query.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                        DTORegistration foundUser = userSnapshot.getValue(DTORegistration.class);
                        if (foundUser != null) {
                            etName.setText(foundUser.getName());
                            etFullName.setText(foundUser.getSurname());
                            etMarkCar.setText(foundUser.getMarkCar());
                            etNumberCar.setText(foundUser.getNumberCar());
                            etPhone.setText(foundUser.getPhone());

                            editFriendId = foundUser.getuId();
                            isUserFoundFromDb = true;
                        }
                    }
                } else {
                    isUserFoundFromDb = false;
                    editFriendId = null;
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), "Издөө катасы: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void resetSearchState() {
        isUserFoundFromDb = false;
        editFriendId = null;
    }


      private void fillFieldsForEdit(DTOFriends friend) {
        editFriendId = friend.getuId();
        etName.setText(friend.getName());
        etFullName.setText(friend.getSurname());
        etMarkCar.setText(friend.getMarkCar());
        etNumberCar.setText(friend.getNumberCar());
        etStatus.setText(friend.getStatus());
        etPhone.setText(friend.getPhone());
        btnSave.setText("Жаңыртуу");
    }

    private void saveFriendToFirebase() {
        if (getArguments() == null && !isUserFoundFromDb) {
            Toast.makeText(getContext(), "Ката: Мындай Email менен колдонуучу катталган эмес!", Toast.LENGTH_LONG).show();
            return;
        }

        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(getContext(), "Аты жана Email талаасы бош болбошу керек", Toast.LENGTH_SHORT).show();
            return;
        }

        if (userRef == null) return;
        if (editFriendId == null) {
            Toast.makeText(getContext(), "Алгач катталган колдонуучунун Email-ин киргизиңиз", Toast.LENGTH_SHORT).show();
            return;
        }

        DTOFriends friendData = new DTOFriends(
                editFriendId,
                etFullName.getText().toString().trim(),
                name,
                phone,
                email,
                etMarkCar.getText().toString().trim(),
                etNumberCar.getText().toString().trim(),
                "", "",
                false, false, 0, 0,
                etStatus.getText().toString().trim()
        );

        userRef.child(editFriendId).setValue(friendData).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(getContext(), "Дос ийгиликтүү кошулду!", Toast.LENGTH_SHORT).show();
                getParentFragmentManager().popBackStack();
            } else {
                Toast.makeText(getContext(), "Сактоо катасы", Toast.LENGTH_SHORT).show();
            }
        });
    }
}