package com.example.app;

public class Instructor {
    private String inst_Id;
    private String inst_Name;
    private String password;

    public Instructor(String inst_Id, String inst_Name,String password) {
        this.inst_Id = inst_Id;
        this.inst_Name = inst_Name;
        this.password=password;
    }

    public String getInst_Id() {
        return inst_Id;
    }

    public String getInst_Name() {
        return inst_Name;
    }

    public void setInst_Id(String inst_Id) {
        this.inst_Id = inst_Id;
    }

    public void setInst_Name(String inst_Name) {
        this.inst_Name = inst_Name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
