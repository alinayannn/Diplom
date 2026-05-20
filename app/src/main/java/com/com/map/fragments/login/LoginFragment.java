package com.com.map.fragments.login;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import com.com.map.MainActivity;
import com.com.map.R;
import com.com.map.model.UserSessionManager;
import com.com.map.service.LoginService;

public class LoginFragment extends Fragment {

    private Button loginButton;
    private Button registrationButton;
    private EditText loginText;
    private EditText passwordText;
    private LoginService loginService;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        loginService = new LoginService();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_login, container, false);

        loginText = v.findViewById(R.id.editTextText);
        passwordText = v.findViewById(R.id.editTextNumber);
        loginButton = v.findViewById(R.id.button);
        registrationButton = v.findViewById(R.id.registrationButton);

        registrationButton.setOnClickListener(v1 -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new RegistrationFragmentOne())
                    .addToBackStack(null)
                    .commit();
        });

        loginButton.setOnClickListener(v1 -> {
            String inputLogin = loginText.getText().toString().trim();
            String inputPassword = passwordText.getText().toString().trim();

            if (TextUtils.isEmpty(inputLogin) || TextUtils.isEmpty(inputPassword)) {
                Toast.makeText(getContext(), "Сураныч, логин жана сырсөздү жазыңыз!", Toast.LENGTH_SHORT).show();
            } else {
                loginService.loginUser(inputLogin, inputPassword,
                        user -> {
                            UserSessionManager.getInstance().setUser(user);
                            Toast.makeText(getContext(), " Кош келиңиз! " + user.getName(), Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(getContext(), MainActivity.class));
                            if (getActivity() != null) getActivity().finish();
                        },
                        errorMessage -> {
                            Toast.makeText(getContext(), errorMessage, Toast.LENGTH_SHORT).show();
                        });
            }
        });

        return v;
    }
}