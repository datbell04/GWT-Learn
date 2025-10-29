package com.hello.shared.model;

import java.io.Serializable;

public class FieldTriple implements Serializable {
    private String value;
    private String label;
    private String meta;

    public FieldTriple() {}

    public FieldTriple(String value, String label, String meta) {
        this.value = value;
        this.label = label;
        this.meta = meta;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getMeta() {
        return meta;
    }

    public void setMeta(String meta) {
        this.meta = meta;
    }

    @Override
    public String toString() {
        return "FieldTriple{" +
                "value='" + value + '\'' +
                ", label='" + label + '\'' +
                ", meta='" + meta + '\'' +
                '}';
    }
}