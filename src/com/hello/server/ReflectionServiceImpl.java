package com.hello.server;

import com.google.gwt.user.server.rpc.RemoteServiceServlet;
import com.hello.shared.rpc.ReflectionService;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class ReflectionServiceImpl extends RemoteServiceServlet implements ReflectionService {
    @Override
    public List<String> getFieldNames(String className) {
        List<String> fieldNames = new ArrayList<>();
        Class<?> clazz = null;
        try {
            if ("Student".equals(className)) {
                clazz = com.hello.shared.model.Student.class;
            } else if ("Teacher".equals(className)) {
                clazz = com.hello.shared.model.Teacher.class;
            } else {
                throw new IllegalArgumentException("Unknown class: " + className);
            }
            Field[] fields = clazz.getDeclaredFields();
            for (Field field : fields) {
                fieldNames.add(field.getName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fieldNames;
    }
}