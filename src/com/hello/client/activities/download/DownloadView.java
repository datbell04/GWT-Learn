package com.hello.client.activities.download;

import com.google.gwt.user.client.ui.FlexTable;
import org.gwtbootstrap3.client.ui.Button;
import com.hello.client.activities.basic.BasicView;
import java.util.List;
import com.hello.shared.model.Student;
import com.google.gwt.user.client.ui.FileUpload;
import com.google.gwt.user.client.ui.SimplePanel;
import java.util.LinkedHashMap;

public interface DownloadView extends BasicView {
//    void setStudentTable(List<Student> students); // Không dùng nữa, để tương thích cũ
    void setStudentTableFromMap(List<LinkedHashMap<String, String>> studentMaps);
    Button getDownloadExcelButton();
    Button getDownloadFullExcelButton(); 
    Button getWroteExcelButton();
    FlexTable getStudentTable();
    FileUpload getExcelFileUpload();
    Button getSelectFieldsButton();
    SimplePanel getFieldsPanel();
    List<String> getSelectedFields();
    void showFieldsCheckboxes(List<String> fieldNames);
}