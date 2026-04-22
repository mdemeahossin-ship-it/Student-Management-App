package com.maruf.studentapp;

public class Contact_Model {
    String name;
    String Phone;

    public Contact_Model(String name, String phone) {
        this.name = name;
        Phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return Phone;
    }
}
