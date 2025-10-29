package com.hello.shared.model;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public final class ModelUtils {
    private ModelUtils() {}

    public static List<LinkedHashMap<String, String>> toMapList(List<? extends Mappable> models) {
        List<LinkedHashMap<String, String>> maps = new ArrayList<>();
        if (models == null) return maps;
        for (Mappable m : models) {
            maps.add(m.toMap());
        }
        return maps;
    }
}