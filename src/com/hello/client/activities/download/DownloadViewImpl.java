package com.hello.client.activities.download;

import com.hello.client.activities.basic.AbstractFieldsTableViewImpl;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.Button;
import com.google.gwt.core.client.GWT;
import com.google.gwt.user.client.ui.FlexTable;
import java.util.List;
import java.util.LinkedHashMap;
import com.hello.shared.model.Student;
import com.google.gwt.user.client.ui.FileUpload;
import com.google.gwt.user.client.ui.SimplePanel;

public class DownloadViewImpl extends AbstractFieldsTableViewImpl implements DownloadView {

    interface Binder extends UiBinder<Widget, DownloadViewImpl> {}
    private static Binder uiBinder = GWT.create(Binder.class);

    @UiField Button downloadExcelButton;
    @UiField Button downloadFullExcelButton; 
    @UiField Button wroteExcelButton;
    @UiField FlexTable studentTable;
    @UiField FileUpload excelFileUpload;
    @UiField Button selectFieldsButton;
    @UiField SimplePanel fieldsPanel;

    private Widget widget;

    public DownloadViewImpl() {
        widget = uiBinder.createAndBindUi(this);
        initFieldsPanel(fieldsPanel);
        initDataTableAndEntity(studentTable, "Student");
    }

    @Override
    public Widget asWidget() {
        return widget;
    }

    @Override
    public Button getDownloadExcelButton() {
        return downloadExcelButton;
    }

    @Override
    public Button getDownloadFullExcelButton() {
        return downloadFullExcelButton;
    }
    @Override
    public Button getWroteExcelButton() {
        return wroteExcelButton;
    }
    @Override
    public FlexTable getStudentTable() {
        return studentTable;
    }
    public FileUpload getExcelFileUpload() {
        return excelFileUpload;
    }
    public Button getSelectFieldsButton() {
        return selectFieldsButton;
    }

//    @Override
//    public void setStudentTable(List<Student> students) {
//        // Không dùng nữa, thay bằng setStudentTableFromMap
//    }

    @Override
    public void setStudentTableFromMap(List<LinkedHashMap<String, String>> studentMaps) {
        setTableFromMap(studentMaps);
    }
}