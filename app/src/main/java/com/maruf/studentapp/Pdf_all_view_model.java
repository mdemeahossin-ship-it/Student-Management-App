package com.maruf.studentapp;

public class Pdf_all_view_model {

    String Id;
    String title;
    String filePath;

    public Pdf_all_view_model(String id, String title, String filePath) {
        Id = id;
        this.title = title;
        this.filePath = filePath;
    }

    public String getId() {
        return Id;
    }

    public String getTitle() {
        return title;
    }

    public String getFilePath() {
        return filePath;
    }
}
