package com.evanthai.insuranceappversion1.models;

import net.sourceforge.jtds.jdbc.DateTime;

import java.io.Serializable;


class PatientAccount implements Serializable {
    private int id;
    private String user_name,password,email;

    private DateTime loginTime;

    //Constructor here

    public PatientAccount(int id, String user_name, String password, String email, DateTime loginTime) {
        this.id = id;
        this.user_name = user_name;
        this.password = password;
        this.email = email;
        this.loginTime = loginTime;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public DateTime getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(DateTime loginTime) {
        this.loginTime = loginTime;
    }
//Setter and getter here


}
