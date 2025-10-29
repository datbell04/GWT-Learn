package com.hello.client.activities.dlTeacher;

import com.google.gwt.user.client.ui.FlexTable;
import org.gwtbootstrap3.client.ui.Button;
import com.hello.client.activities.basic.BasicView;
import java.util.List;
import com.hello.shared.model.Teacher;
import com.google.gwt.user.client.ui.SimplePanel;
import java.util.LinkedHashMap;

public interface DlTeacherView extends BasicView {
    void setTeacherTable(List<Teacher> teachers);
    FlexTable getTeacherTable();
    Button getSelectFieldsButton();
    SimplePanel getFieldsPanel();
    List<String> getSelectedFields();
    void showFieldsCheckboxes(List<String> fieldNames);
    void setTeacherTableFromMap(List<LinkedHashMap<String, String>> teacherMaps);
}