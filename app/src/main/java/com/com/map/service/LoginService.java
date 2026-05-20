package com.com.map.service;

import com.com.map.config.FirebaseConfig;
import com.com.map.model.dto.DTORegistration;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.Query;

import java.util.function.Consumer;

public class LoginService {
    private final DatabaseReference databaseReference;

    public LoginService() {
        this.databaseReference = FirebaseConfig.getDatabaseReference("users");
    }

    public void loginUser(String email, String password, Consumer<DTORegistration> onSuccess, Consumer<String> onFailure) {
        Query query = databaseReference.orderByChild("email").equalTo(email);

        query.get().addOnCompleteListener(task -> {
            if (!task.isSuccessful()) {
                onFailure.accept("Тармак катасы: " + task.getException().getMessage());
                return;
            }

            DataSnapshot snapshot = task.getResult();
            if (snapshot.exists()) {
                for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                    DTORegistration user = userSnapshot.getValue(DTORegistration.class);

                    if (user != null && user.getPassword().equals(password)) {
                        onSuccess.accept(user);
                        return;
                    }
                }
                onFailure.accept("Сырсөз туура эмес");
            } else {
                onFailure.accept("Колдонуучу табылган жок");
            }
        });
    }
}