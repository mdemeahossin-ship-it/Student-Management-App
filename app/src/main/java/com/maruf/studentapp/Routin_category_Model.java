package com.maruf.studentapp;

public class Routin_category_Model {
    String tvid;

    String tvTITLE;
    String tvtime;

    public Routin_category_Model(String tvid, String tvTITLE, String tvtime) {
        this.tvid = tvid;
        this.tvTITLE = tvTITLE;
        this.tvtime = tvtime;
    }

    public String getTvid() {
        return tvid;
    }

    public String getTvTITLE() {
        return tvTITLE;
    }

    public String getTvtime() {
        return tvtime;
    }
}
