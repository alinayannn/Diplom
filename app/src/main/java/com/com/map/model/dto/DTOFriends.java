package com.com.map.model.dto;

import java.io.Serializable;

public class DTOFriends implements Serializable{
    private String uId, surname, name, phone, email;
    private String markCar, numberCar;
    private String geoLocation, lastUpdate;
    private String status;
    private boolean is_crashed, crash_candidate;
    private int crash_severity, motion_score;

    public DTOFriends() {
    }

    public DTOFriends(String uId, String surname, String name, String phone, String email, String markCar, String numberCar, String geoLocation, String lastUpdate, boolean is_crashed, boolean crash_candidate, int crash_severity, int motion_score, String status) {
        this.uId = uId;
        this.surname = surname;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.markCar = markCar;
        this.numberCar = numberCar;
        this.geoLocation = geoLocation;
        this.lastUpdate = lastUpdate;
        this.is_crashed = is_crashed;
        this.crash_candidate = crash_candidate;
        this.crash_severity = crash_severity;
        this.motion_score = motion_score;
        this.status = status;
    }

    public String getuId() {
        return uId;
    }

    public void setuId(String uId) {
        this.uId = uId;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMarkCar() {
        return markCar;
    }

    public void setMarkCar(String markCar) {
        this.markCar = markCar;
    }

    public String getNumberCar() {
        return numberCar;
    }

    public void setNumberCar(String numberCar) {
        this.numberCar = numberCar;
    }

    public String getGeoLocation() {
        return geoLocation;
    }

    public void setGeoLocation(String geoLocation) {
        this.geoLocation = geoLocation;
    }

    public String getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(String lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public boolean isIs_crashed() {
        return is_crashed;
    }

    public void setIs_crashed(boolean is_crashed) {
        this.is_crashed = is_crashed;
    }

    public boolean isCrash_candidate() {
        return crash_candidate;
    }

    public void setCrash_candidate(boolean crash_candidate) {
        this.crash_candidate = crash_candidate;
    }

    public int getCrash_severity() {
        return crash_severity;
    }

    public void setCrash_severity(int crash_severity) {
        this.crash_severity = crash_severity;
    }

    public int getMotion_score() {
        return motion_score;
    }

    public void setMotion_score(int motion_score) {
        this.motion_score = motion_score;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
