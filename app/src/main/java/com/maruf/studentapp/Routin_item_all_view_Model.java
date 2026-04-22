package com.maruf.studentapp;

public class Routin_item_all_view_Model {
    String background_COLOR_and_title;
    String id;
    String TItle_1;
    String TItle_2;
    String TItle_3;


    public Routin_item_all_view_Model(String background_COLOR_and_title, String id, String TItle_1, String TItle_2, String TItle_3) {
        this.background_COLOR_and_title = background_COLOR_and_title;
        this.id = id;
        this.TItle_1 = TItle_1;
        this.TItle_2 = TItle_2;
        this.TItle_3 = TItle_3;
    }

    public String getBackground_COLOR_and_title() {
        return background_COLOR_and_title;
    }

    public String getId() {
        return id;
    }

    public String getTItle_1() {
        return TItle_1;
    }

    public String getTItle_2() {
        return TItle_2;
    }

    public String getTItle_3() {
        return TItle_3;
    }
}
