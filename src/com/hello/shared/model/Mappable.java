package com.hello.shared.model;

import java.util.LinkedHashMap;

public interface Mappable {
    LinkedHashMap<String, String> toMap();
}