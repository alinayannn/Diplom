package com.com.map.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.com.map.R;
import com.com.map.fragments.profile.AboutCarFragment;
import com.com.map.fragments.profile.AboutFriendsFragment;
import com.com.map.fragments.profile.AboutMeFragment;
import com.com.map.model.dto.DTORegistration;
import com.com.map.model.UserSessionManager;

public class ProfileFragment extends Fragment {
    private TextView aboutMe, friends, myCar;
    private TextView userName, userEmail;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_profile, container, false);
        aboutMe = v.findViewById(R.id.textView4);
        friends = v.findViewById(R.id.textView2);
        myCar = v.findViewById(R.id.textView3);

        userName = v.findViewById(R.id.textView5);
        userEmail = v.findViewById(R.id.textView6);

        DTORegistration currentUser = UserSessionManager.getInstance().getUser();
        if (currentUser != null) {
            if (userName != null) {
                userName.setText("ФИО: "+currentUser.getName() + " " + currentUser.getSurname());
            }
            if (userEmail != null) {
                userEmail.setText("Почтасы: " +currentUser.getEmail());
            }
        }

        aboutMe.setOnClickListener(view -> {
            replaceFragment(new AboutMeFragment());
        });

        friends.setOnClickListener(view -> {
            replaceFragment(new AboutFriendsFragment());
        });

        myCar.setOnClickListener(view -> {
            replaceFragment(new AboutCarFragment());
        });

        return v;

    }

    private void replaceFragment(Fragment fragment) {
        getParentFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}