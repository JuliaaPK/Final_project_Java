package ru.praktikum.user;

public class User {
    private String email;
    private String password;
    private String submitPassword;

    public User(String email, String password) {
        this.email = email;
        this.password = password;
        this.submitPassword = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRepeatedPassword() {
        return submitPassword;
    }

    public void setRepeatedPassword(String repeatedPassword) {
        this.submitPassword = repeatedPassword;
    }
}