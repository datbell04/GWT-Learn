package com.hello.shared.model;

import java.io.Serializable;
import java.util.LinkedHashMap;

public class Teacher implements Serializable, Mappable {
    private int stt;
    private String name;
    private String idClass;

    public Teacher() {
    }

    public Teacher(int stt, String name, String idClass) {
        this.stt = stt;
        this.name = name;
        this.idClass = idClass;
    }

    public int getStt() {
        return stt;
    }

    public String getName() {
        return name;
    }

    public String getIdClass() {
        return idClass;
    }

    public LinkedHashMap<String, String> toMap() {
        LinkedHashMap<String, String> map = new LinkedHashMap<>();
        map.put("stt", String.valueOf(this.stt));
        map.put("name", this.name);
        map.put("idClass", this.idClass);
        return map;
    }
}