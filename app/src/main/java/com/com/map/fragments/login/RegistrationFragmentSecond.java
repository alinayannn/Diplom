package com.com.map.fragments.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.com.map.MainActivity;
import com.com.map.R;
import com.com.map.model.dto.DTORegistration;
import com.com.map.model.UserSessionManager;
import com.com.map.service.UserRegistrationService;

public class RegistrationFragmentSecond extends Fragment {
    private Button loginButton;
    private String surname, name, phone, email, password;
    private EditText markCar, numberCar;
    private UserRegistrationService registrationService;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        registrationService = new UserRegistrationService();
        if (getArguments() != null) {
            surname = getArguments().getString("фамилия");
            name = getArguments().getString("аты");
            phone = getArguments().getString("телефон");
            email = getArguments().getString("email");
            password = getArguments().getString("сырсөз");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.registation_page2, container, false);

        markCar = v.findViewById(R.id.editTextText);
        numberCar = v.findViewById(R.id.editTextNumber);
        loginButton = v.findViewById(R.id.button);

        loginButton.setOnClickListener(v1 -> {
            String markCarSt = markCar.getText().toString().trim();
            String numberCarSt = numberCar.getText().toString().trim();

            if (!markCarSt.isEmpty() && !numberCarSt.isEmpty()) {
                loginButton.setEnabled(false);

                registrationService.checkEmailExists(email).addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        if (task.getResult().exists()) {
                            Toast.makeText(getContext(), "Бул email менен аккаунт буга чейин катталган.", Toast.LENGTH_LONG).show();
                            loginButton.setEnabled(true);
                        } else {
                            performRegistration(markCarSt, numberCarSt);
                        }
                    } else {
                        Toast.makeText(getContext(), "Маалыматтар базасын текшерүү катасы.", Toast.LENGTH_SHORT).show();
                        loginButton.setEnabled(true);
                    }
                });
            } else {
                Toast.makeText(getContext(), "Бардык талааларды толтуруңуз.", Toast.LENGTH_SHORT).show();
            }
        });

        return v;
    }

    private void performRegistration(String markCarSt, String numberCarSt) {
        DTORegistration user = new DTORegistration("",
                surname, name, phone, email, password, markCarSt, numberCarSt
        );

        registrationService.registerUser(user)
                .addOnSuccessListener(unused -> {
                    UserSessionManager.getInstance().setUser(user);
                    Toast.makeText(getContext(), "Каттоо ийгиликтүү аяктады.", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(getContext(), MainActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(), "Каттоодо ката кетти: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    loginButton.setEnabled(true);
                });
    }
}