package org.example.utilities.enums;

import org.example.constant.Constants;

import java.time.LocalDateTime;

public enum AccountEnum {
    VALID_ACCOUNT_LOGIN("gigigigi@yopmail.com", "nhi0402"),
    VALID_ACCOUNT_REGISTER("minh" +LocalDateTime.now().format(Constants.MyDateTimeFormat.HH_mm_ss) + "@gmail.com", "nhi0402", "nhi0402", "27201200414"),
    ;
    private String username;
    private String password;
    private String confirmPassword;
    private String newPassword;
    private boolean hasToken;
    private String pid;

    AccountEnum(String username, String password) {
        this.username = username;
        this.password = password;
    }

    AccountEnum(String password, String confirmPassword, boolean token) {
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.hasToken = token;
    }

    AccountEnum(String currentPassword, String newPassword, String confirmPassword) {
        this.password = currentPassword;
        this.newPassword = newPassword;
        this.confirmPassword = confirmPassword;
    }

    AccountEnum(String username, String password, String confirmPassword, String pid) {
        this.username = username;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.pid = pid;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public String getConfirmPassword() {
        return this.confirmPassword;
    }

    public String getNewPassword() {
        return this.newPassword;
    }

    public String getPID() {
        return this.pid;
    }

    public boolean getToken() {
        return this.hasToken;
    }
}
