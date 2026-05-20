package com.com.map.service;

import com.com.map.config.FirebaseConfig;
import com.com.map.model.dto.DTORegistration;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot; // Добавьте этот импорт
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class UserRegistrationService {
    private final DatabaseReference databaseReference;

    public UserRegistrationService() {
        this.databaseReference = FirebaseConfig.getDatabaseReference("users");
    }

    public DatabaseReference getUserReference(String uId) {
        return FirebaseDatabase.getInstance().getReference("users").child(uId);
    }

    public Task<DataSnapshot> checkEmailExists(String email) {
        return databaseReference.orderByChild("email").equalTo(email).get();
    }

    public Task<Void> registerUser(DTORegistration userDto) {
        String userId = databaseReference.push().getKey();
        userDto.setuId(userId);
        if (userId == null) return null;

        return databaseReference.child(userId).setValue(userDto);
    }
}