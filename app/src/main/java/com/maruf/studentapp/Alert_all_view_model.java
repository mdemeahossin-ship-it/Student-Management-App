package com.maruf.studentapp;

public class Alert_all_view_model {
    String tv_ID;
    String tv_Title;
    String tv_Description;

    public Alert_all_view_model(String tv_ID, String tv_Title, String tv_Description) {
        this.tv_ID = tv_ID;
        this.tv_Title = tv_Title;
        this.tv_Description = tv_Description;
    }

    public String getTv_ID() {
        return tv_ID;
    }

    public String getTv_Title() {
        return tv_Title;
    }

    public String getTv_Description() {
        return tv_Description;
    }
}
