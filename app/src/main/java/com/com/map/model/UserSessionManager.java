package com.com.map.model;

import com.com.map.model.dto.DTORegistration;

public class UserSessionManager {
    private static UserSessionManager instance;
    private DTORegistration currentUser;

    private UserSessionManager() {}

    public static synchronized UserSessionManager getInstance() {
        if (instance == null) {
            instance = new UserSessionManager();
        }
        return instance;
    }

    public void setUser(DTORegistration user) {
        this.currentUser = user;
    }

    public DTORegistration getUser() {
        return currentUser;
    }
}
