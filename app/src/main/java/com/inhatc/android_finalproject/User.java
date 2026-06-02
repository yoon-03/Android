package com.inhatc.android_finalproject;

public class User {
    public String name;
    public String phone;
    public String guardian;
    public String id;
    public String password;

    public User() {
    }

    public User(String name, String phone, String guardian, String id, String password) {
        this.name = name;
        this.phone = phone;
        this.guardian = guardian;
        this.id = id;
        this.password = password;
    }
}