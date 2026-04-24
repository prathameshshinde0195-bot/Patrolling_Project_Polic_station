package com.sveri.patrollingproject;

public class RegisterModel {
    String bkno,name,post,ph,addr;

    public RegisterModel(String bkno, String name, String post, String ph, String addr) {
        this.bkno = bkno;
        this.name = name;
        this.post = post;
        this.ph = ph;
        this.addr = addr;
    }

    public String getBkno() {
        return bkno;
    }

    public String getName() {
        return name;
    }

    public String getPost() {
        return post;
    }

    public String getPh() {
        return ph;
    }

    public String getAddr() {
        return addr;
    }
}
