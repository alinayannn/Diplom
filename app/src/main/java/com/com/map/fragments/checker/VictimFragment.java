package com.com.map.fragments.checker;

import android.os.Bundle;
import android.view.LayoutInflater;import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.com.map.R;
import com.com.map.fragments.CrashMapFragment;
import com.com.map.model.dto.DTORegistration;
import com.com.map.model.UserSessionManager;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class VictimFragment extends Fragment {
    private TextView crashGeo;
    private TextView crashInformation;
    private DatabaseReference userRef;
    private String currentGeoLocation = "";
    private String victimId = null;
    private ValueEventListener victimListener;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_victim, container, false);

        crashGeo = view.findViewById(R.id.textView3);
        crashInformation = view.findViewById(R.id.textView2);

        if (getArguments() != null) {
            victimId = getArguments().getString("victim_id");
        }

        if (victimId == null) {
            DTORegistration currentUser = UserSessionManager.getInstance().getUser();
            if (currentUser != null) {
                victimId = currentUser.getuId();
            }
        }

        if (victimId != null) {
            userRef = FirebaseDatabase.getInstance().getReference("users").child(victimId);
            listenForUserChanges();
        } else {
            crashInformation.setText("Ката: Маалыматтар табылган жок.");
        }

        crashGeo.setOnClickListener(v -> {
            if (!currentGeoLocation.isEmpty()) {
                CrashMapFragment mapFragment = new CrashMapFragment();
                Bundle args = new Bundle();
                args.putString("coordinates", currentGeoLocation);
                mapFragment.setArguments(args);

                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, mapFragment)
                        .addToBackStack(null)
                        .commit();
            } else {
                Toast.makeText(getContext(), "Координаттар алынган жок", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void listenForUserChanges() {
        victimListener = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists() && isAdded()) {
                    try {
                        DTORegistration user = snapshot.getValue(DTORegistration.class);

                        if (user != null) {
                            currentGeoLocation = (user.getGeoLocation() != null) ? user.getGeoLocation() : "";

                            String status = snapshot.child("status").getValue(String.class);
                            String lastUpdate = snapshot.child("lastUpdate").getValue(String.class);

                            String message = String.format(
                                    "Шашылыш билдирүү!\n%s %s кырсыкка кабылды\n\n" +
                                            "Системанын статусу: %s\n" +
                                            "Марка авто: %s (%s)\n\n" +
                                            "Координаттар: %s\n" +
                                            "Убактысы:: %s\n\n" +
                                            "Куткаруу кызматтары кабардар кылынды.",
                                    user.getName(),
                                    user.getSurname(),
                                    (status != null ? status : "ACCIDENT!"),
                                    user.getMarkCar(),
                                    user.getNumberCar(),
                                    (!currentGeoLocation.isEmpty() ? currentGeoLocation : "Аныкталууда..."),
                                    (lastUpdate != null ? lastUpdate : "Жаңы эле")
                            );

                            crashInformation.setText(message);
                            crashGeo.setText("Картадан көрүү: " + currentGeoLocation);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        };
        userRef.addValueEventListener(victimListener);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (userRef != null && victimListener != null) {
            userRef.removeEventListener(victimListener);
        }
    }
}