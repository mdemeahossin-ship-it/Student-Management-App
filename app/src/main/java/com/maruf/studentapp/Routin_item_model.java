package com.maruf.studentapp;

public class Routin_item_model {

    String background_color_and_title;
    String title_1;
    String title_2;
    String title_3;

    public Routin_item_model(String background_color_and_title, String title_1, String title_2, String title_3) {
        this.background_color_and_title = background_color_and_title;
        this.title_1 = title_1;
        this.title_2 = title_2;
        this.title_3 = title_3;
    }


    public String getBackground_color_and_title() {
        return background_color_and_title;
    }

    public String getTitle_1() {
        return title_1;
    }

    public String getTitle_2() {
        return title_2;
    }

    public String getTitle_3() {
        return title_3;
    }
}
