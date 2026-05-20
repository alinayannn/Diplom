package com.com.map.fragments.login;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.com.map.R;

public class RegistrationFragmentOne extends Fragment {
    private Button continueButton;
    private EditText surnameText;
    private EditText nameText;
    private EditText phoneText;

    private EditText emailText;
    private EditText passwordText;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.registation_page1, container, false);

        continueButton = v.findViewById(R.id.button);
        surnameText = v.findViewById(R.id.editTextText);
        nameText = v.findViewById(R.id.editTextText2);
        phoneText = v.findViewById(R.id.editTextPhone);
        emailText = v.findViewById(R.id.editTextTextEmailAddress);
        passwordText = v.findViewById(R.id.editTextTextPassword);


        continueButton.setOnClickListener(v1 -> {

            String surname = surnameText.getText().toString();
            String name = nameText.getText().toString();
            String phone = phoneText.getText().toString();
            String email = emailText.getText().toString();
            String password = passwordText.getText().toString();

            if (surname.isEmpty() || name.isEmpty() || phone.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(getContext(), "Сураныч, бардык талааларды толтуруңуз", Toast.LENGTH_SHORT).show();
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("фамилия", surname);
                bundle.putString("аты", name);
                bundle.putString("телефон", phone);
                bundle.putString("email", email);
                bundle.putString("сырсөз", password);

                Fragment secondFragment = new RegistrationFragmentSecond();
                secondFragment.setArguments(bundle);

                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, secondFragment)
                        .addToBackStack(null)
                        .commit();
            }

        });

        return v;
    }
}