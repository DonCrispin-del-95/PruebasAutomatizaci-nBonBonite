package com.bonbonite.automation.models;

public class LoginCredentials {

    private final String identificationNumber;
    private final String password;

    public LoginCredentials(String identificationNumber, String password) {
        this.identificationNumber = identificationNumber;
        this.password = password;
    }

    public String getIdentificationNumber() {
        return identificationNumber;
    }

    public String getPassword() {
        return password;
    }
}
