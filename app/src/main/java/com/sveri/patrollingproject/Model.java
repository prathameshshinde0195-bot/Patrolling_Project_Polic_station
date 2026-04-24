package com.sveri.patrollingproject;

public class Model {
    private String bukkelNo;
    private String post;
    private String date;
    private String time;
    private String regAct;
    private String spAct;
    private String location;
    private String photo;




    public Model(String bukkelNo, String post, String regAct, String spAct, String location, String date, String time,String photo) {
        this.bukkelNo = bukkelNo;
        this.post = post;
        this.date = date;
        this.time = time;
        this.regAct = regAct;
        this.spAct = spAct;
        this.location = location;
        this.photo=photo;
    }

    public String getBukkelNo() {
        return bukkelNo;
    }

    public String getPost() {
        return post;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRegAct() {
        return regAct;
    }

    public String getSpAct() {
        return spAct;
    }

    public String getLocation() {
        return location;
    }

    public String getPhoto() {
        return photo;
    }
}
