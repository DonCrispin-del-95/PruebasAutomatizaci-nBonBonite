
package com.bonbonite.automation.models;

public class RegisterInformation {

    private final String userId;
    private final String userName;
    private final String userLastName;
    private final String userEmail;
    private final String userPassword;
    private final String confirmPassword;

    public RegisterInformation(
            String userId,
            String userName,
            String userLastName,
            String userEmail,
            String userPassword,
            String confirmPassword
    ) {
        this.userId = userId;
        this.userName = userName;
        this.userLastName = userLastName;
        this.userEmail = userEmail;
        this.userPassword = userPassword;
        this.confirmPassword = confirmPassword;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserLastName() {
        return userLastName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }
}
