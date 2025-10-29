package com.hello.shared.model;

import java.io.Serializable;
import java.util.LinkedHashMap;

public class Student implements Serializable, Mappable {
    private int stt;
    private String mssv;
    private String name;
    private String sex;
    private String idProvince;

    public Student() {}

    public Student(int stt, String mssv, String name, String sex, String idProvince) {
        this.stt = stt;
        this.mssv = mssv;
        this.name = name;
        this.sex = sex;
        this.idProvince = idProvince;
    }

    public int getStt() {
        return stt;
    }

    public void setStt(int stt) {
        this.stt = stt;
    }

    public String getMssv() {
        return mssv;
    }

    public void setMssv(String mssv) {
        this.mssv = mssv;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getIdProvince() {
        return idProvince;
    }

    public void setIdProvince(String idProvince) {
        this.idProvince = idProvince;
    }

    public LinkedHashMap<String, String> toMap() {
        LinkedHashMap<String, String> map = new LinkedHashMap<>();
        map.put("stt", String.valueOf(this.stt));
        map.put("mssv", this.mssv);
        map.put("name", this.name);
        map.put("sex", this.sex);
        map.put("idProvince", this.idProvince);
        return map;
    }
}