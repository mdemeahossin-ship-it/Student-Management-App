package com.maruf.studentapp;

public class Contact_all_view_Model {
    String id;
    String name;
    String phone;

    public Contact_all_view_Model(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}
