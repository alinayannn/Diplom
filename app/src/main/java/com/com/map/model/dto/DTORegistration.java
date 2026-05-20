package com.com.map.model.dto;

import com.google.firebase.database.PropertyName;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DTORegistration {
    private String uId, surname, name, phone, email, password;

    private String markCar, numberCar;

    private String carModel, carYear, carBodyType, carColor, carVin, carRegistrationDate, carInsuranceExpiry, carExteriorDescription;

    private String geoLocation, status, lastUpdate, lastMotionScore;
    private boolean is_crashed, isMoving, crash_candidate = true;
    private int crash_severity, motion_score;

    private List<DTOFriends> friendsList;


    public DTORegistration() {}

    public DTORegistration(String uId, String surname, String name, String phone,
                           String email, String password, String markCar, String numberCar) {
        this.uId = uId;
        this.surname = surname;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.password = password;
        this.markCar = markCar;
        this.numberCar = numberCar;

        friendsList = new ArrayList<>();
        this.geoLocation = "";
        this.status = "Normal";
        this.is_crashed = false;

        // Инициализация новых полей пустыми строками во избежание null
        this.carModel = "";
        this.carYear = "";
        this.carBodyType = "";
        this.carColor = "";
        this.carVin = "";
        this.carRegistrationDate = "";
        this.carInsuranceExpiry = "";
        this.carExteriorDescription = "";
    }

    public String getCarModel() { return carModel; }
    public void setCarModel(String carModel) { this.carModel = carModel; }

    public String getCarYear() { return carYear; }
    public void setCarYear(String carYear) { this.carYear = carYear; }

    public String getCarBodyType() { return carBodyType; }
    public void setCarBodyType(String carBodyType) { this.carBodyType = carBodyType; }

    public String getCarColor() { return carColor; }
    public void setCarColor(String carColor) { this.carColor = carColor; }

    public String getCarVin() { return carVin; }
    public void setCarVin(String carVin) { this.carVin = carVin; }

    public String getCarRegistrationDate() { return carRegistrationDate; }
    public void setCarRegistrationDate(String carRegistrationDate) { this.carRegistrationDate = carRegistrationDate; }

    public String getCarInsuranceExpiry() { return carInsuranceExpiry; }
    public void setCarInsuranceExpiry(String carInsuranceExpiry) { this.carInsuranceExpiry = carInsuranceExpiry; }

    public String getCarExteriorDescription() { return carExteriorDescription; }
    public void setCarExteriorDescription(String carExteriorDescription) { this.carExteriorDescription = carExteriorDescription; }

    public String getuId() { return uId; }
    public void setuId(String uId) { this.uId = uId; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getMarkCar() { return markCar; }
    public void setMarkCar(String markCar) { this.markCar = markCar; }

    public String getNumberCar() { return numberCar; }
    public void setNumberCar(String numberCar) { this.numberCar = numberCar; }

    public String getGeoLocation() { return geoLocation; }
    public void setGeoLocation(String geoLocation) { this.geoLocation = geoLocation; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(String lastUpdate) { this.lastUpdate = lastUpdate; }

    public String getLastMotionScore() { return lastMotionScore; }
    public void setLastMotionScore(String lastMotionScore) { this.lastMotionScore = lastMotionScore; }

    public boolean isIs_crashed() { return is_crashed; }
    public void setIs_crashed(boolean is_crashed) { this.is_crashed = is_crashed; }

    public boolean isMoving() { return isMoving; }
    public void setMoving(boolean moving) { isMoving = moving; }

    public boolean isCrash_candidate() { return crash_candidate; }
    public void setCrash_candidate(boolean crash_candidate) { this.crash_candidate = crash_candidate; }

    public int getCrash_severity() { return crash_severity; }
    public void setCrash_severity(int crash_severity) { this.crash_severity = crash_severity; }

    public int getMotion_score() { return motion_score; }
    public void setMotion_score(int motion_score) { this.motion_score = motion_score; }

    public List<DTOFriends> getFriendsList() {
        return friendsList;
    }

    public void setFriendsList(List<DTOFriends> friendsList) {
        this.friendsList = friendsList;
    }
}