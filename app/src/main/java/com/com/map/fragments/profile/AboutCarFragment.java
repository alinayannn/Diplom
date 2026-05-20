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

public class AboutCarFragment extends Fragment {
    private Button back, add;
    private TextView information;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.profile_page_about_car, container, false);
        back = v.findViewById(R.id.button3);
        add = v.findViewById(R.id.button);
        information = v.findViewById(R.id.textView10);

        add.setOnClickListener(view ->{
            Bundle bundle = new Bundle();
            Fragment secondFragment = new AddCarFragment();
            secondFragment.setArguments(bundle);

            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, secondFragment)
                    .addToBackStack(null)
                    .commit();
        });

        DTORegistration currentUser = UserSessionManager.getInstance().getUser();
        if (currentUser != null) {
            information.setText(
                    "Маркасы: " + currentUser.getMarkCar() + "\n\n" +
                    "Модели: " + currentUser.getCarModel() + "\n\n" +
                    "Чыккан жылы: " + currentUser.getCarYear() + "\n\n" +
                    "Кузов тиби: " + currentUser.getCarBodyType() + "\n\n" +
                    "Түсү: " + currentUser.getCarColor() + "\n\n" +
                    "VIN-номери: " + currentUser.getCarVin() + "\n\n" +
                    "Госномери: " + currentUser.getNumberCar() + "\n\n" +
                    "Каталган датасы " + currentUser.getCarRegistrationDate() + "\n\n" +
                    "Камсыздандыруу мөөнөтү " + currentUser.getCarInsuranceExpiry() + "\n\n" +
                    "Сырткы сүрөттөмө: " + currentUser.getCarExteriorDescription()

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