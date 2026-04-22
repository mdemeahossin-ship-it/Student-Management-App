package com.maruf.studentapp;

public class Banner_all_view_model {
    String id;
    String image_url;

    public Banner_all_view_model(String id, String image_url) {
        this.id = id;
        this.image_url = image_url;
    }

    public String getId() {
        return id;
    }

    public String getImage_url() {
        return image_url;
    }
}
