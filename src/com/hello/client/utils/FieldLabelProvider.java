package com.hello.client.utils;

import java.util.HashMap;
import java.util.Map;

public class FieldLabelProvider {
    private static final Map<String, Map<String, String>> modelFieldLabels = new HashMap<>();

    static {
        // Student
        Map<String, String> studentLabels = new HashMap<>();
        studentLabels.put("stt", "STT");
        studentLabels.put("mssv", "MSSV");
        studentLabels.put("name", "Họ tên");
        studentLabels.put("sex", "Giới tính");
        studentLabels.put("idProvince", "Mã Tỉnh");
        modelFieldLabels.put("Student", studentLabels);

        // Teacher
        Map<String, String> teacherLabels = new HashMap<>();
        teacherLabels.put("stt", "STT");
        teacherLabels.put("name", "Tên GV");
        teacherLabels.put("idClass", "Mã lớp");
        modelFieldLabels.put("Teacher", teacherLabels);
    }

    public static String getLabel(String modelName, String fieldName) {
        Map<String, String> labels = modelFieldLabels.get(modelName);
        if (labels != null && labels.containsKey(fieldName)) {
            return labels.get(fieldName);
        }
        return fieldName;
    }

    public static Map<String, String> getLabelsForModel(String modelName) {
        Map<String, String> labels = modelFieldLabels.get(modelName);
        return labels != null ? labels : new HashMap<String, String>();
    }
}