package com.com.map.fragments.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.com.map.R;
import com.com.map.model.dto.DTORegistration;
import com.com.map.model.UserSessionManager;

public class AboutMeFragment extends Fragment {
    private TextView information;
    private Button back;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.profile_page_about_me, container, false);
        information = v.findViewById(R.id.textViewCombined);
        back = v.findViewById(R.id.button3);

        DTORegistration currentUser = UserSessionManager.getInstance().getUser();
        if (currentUser != null) {
            information.setText(
                    "ФИО: " + currentUser.getName() + " " + currentUser.getSurname() + "\n\n" +            "Почта: " + currentUser.getEmail() + "\n\n" +
                            "Тел. номуру: " + currentUser.getPhone() + "\n\n" +
                            "Унаа маркасы: " + currentUser.getMarkCar() + "\n\n" +
                            "Унаа номуру: " + currentUser.getNumberCar() + "\n\n" +
                            "Геолокациясы: " + currentUser.getGeoLocation()
            );
        }

        back.setOnClickListener(view -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            } else {
                getParentFragmentManager().beginTransaction().remove(this).commit();
            }
        });

        return v;
    }
}