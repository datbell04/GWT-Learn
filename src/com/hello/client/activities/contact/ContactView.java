package com.hello.client.activities.home;

import java.util.List;
import com.hello.shared.model.Course;
import com.hello.client.activities.basic.BasicView;

public interface ContactView extends BasicView {
    void setCourses(List<Course> courses);
}