package com.com.map.fragments.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.com.map.R;
import com.com.map.model.dto.DTORegistration;
import com.com.map.model.UserSessionManager;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class AddCarFragment extends Fragment {

    private EditText etMark, etModel, etYear, etBodyType, etColor, etVin, etNumber, etRegDate, etInsurance;
    private Button btnSave, btnBack;
    private DatabaseReference userRef;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.profile_page_about_car_add_page, container, false);

        etMark = v.findViewById(R.id.edit_question1for_car);
        etModel = v.findViewById(R.id.edit_question2for_car);
        etYear = v.findViewById(R.id.edit_question3for_car);
        etBodyType = v.findViewById(R.id.edit_question4for_car);
        etColor = v.findViewById(R.id.edit_question5for_car);
        etVin = v.findViewById(R.id.edit_question6for_car);
        etNumber = v.findViewById(R.id.edit_question7for_car);
        etRegDate = v.findViewById(R.id.edit_question8for_car);
        etInsurance = v.findViewById(R.id.edit_question9for_car);

        btnSave = v.findViewById(R.id.button);
        btnBack = v.findViewById(R.id.button3);

        DTORegistration currentUser = UserSessionManager.getInstance().getUser();
        if (currentUser != null && currentUser.getuId() != null) {
            userRef = FirebaseDatabase.getInstance().getReference("users").child(currentUser.getuId());

            fillFieldsFromSession(currentUser);
        }

        btnBack.setOnClickListener(view -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            } else {
                getParentFragmentManager().beginTransaction().remove(this).commit();
            }
        });

        btnSave.setOnClickListener(view -> {
            saveCarDataToFirebase();
        });

        return v;
    }

    private void fillFieldsFromSession(DTORegistration user) {
        etMark.setText(user.getMarkCar());
        etNumber.setText(user.getNumberCar());
        etModel.setText(user.getCarModel());
        etYear.setText(user.getCarYear());
        etBodyType.setText(user.getCarBodyType());
        etColor.setText(user.getCarColor());
        etVin.setText(user.getCarVin());
        etRegDate.setText(user.getCarRegistrationDate());
        etInsurance.setText(user.getCarInsuranceExpiry());
    }

    private void saveCarDataToFirebase() {
        if (userRef == null) {
            Toast.makeText(getContext(), "Ката: колдонуучу кирүү укугу жок", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> carUpdates = new HashMap<>();
        carUpdates.put("markCar", etMark.getText().toString().trim());
        carUpdates.put("carModel", etModel.getText().toString().trim());
        carUpdates.put("carYear", etYear.getText().toString().trim());
        carUpdates.put("carBodyType", etBodyType.getText().toString().trim());
        carUpdates.put("carColor", etColor.getText().toString().trim());
        carUpdates.put("carVin", etVin.getText().toString().trim());
        carUpdates.put("numberCar", etNumber.getText().toString().trim());
        carUpdates.put("carRegistrationDate", etRegDate.getText().toString().trim());
        carUpdates.put("carInsuranceExpiry", etInsurance.getText().toString().trim());

        userRef.updateChildren(carUpdates).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                updateSession(carUpdates);
                Toast.makeText(getContext(), "Унаанын маалыматтары сакталды!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Сактоо катасы", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateSession(Map<String, Object> data) {
        DTORegistration user = UserSessionManager.getInstance().getUser();
        if (user != null) {
            user.setMarkCar((String) data.get("markCar"));
            user.setCarModel((String) data.get("carModel"));
            user.setCarYear((String) data.get("carYear"));
            user.setCarBodyType((String) data.get("carBodyType"));
            user.setCarColor((String) data.get("carColor"));
            user.setCarVin((String) data.get("carVin"));
            user.setNumberCar((String) data.get("numberCar"));
            user.setCarRegistrationDate((String) data.get("carRegistrationDate"));
            user.setCarInsuranceExpiry((String) data.get("carInsuranceExpiry"));

            UserSessionManager.getInstance().setUser(user);
        }
    }
}