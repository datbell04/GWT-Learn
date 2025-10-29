package com.hello.client.activities.dlTeacher;

import com.hello.client.activities.basic.AbstractFieldsTableViewImpl;
import com.google.gwt.uibinder.client.UiBinder;
import com.google.gwt.uibinder.client.UiField;
import com.google.gwt.user.client.ui.Widget;
import org.gwtbootstrap3.client.ui.Button;
import com.google.gwt.core.client.GWT;
import com.google.gwt.user.client.ui.FlexTable;
import java.util.List;
import java.util.LinkedHashMap;
import com.google.gwt.user.client.ui.SimplePanel;

public class DlTeacherViewImpl extends AbstractFieldsTableViewImpl implements DlTeacherView {

    interface Binder extends UiBinder<Widget, DlTeacherViewImpl> {}
    private static Binder uiBinder = GWT.create(Binder.class);

    @UiField FlexTable teacherTable;
    @UiField Button selectFieldsButton;
    @UiField SimplePanel fieldsPanel;

    private Widget widget;

    public DlTeacherViewImpl() {
        super();
        widget = uiBinder.createAndBindUi(this);
        initFieldsPanel(fieldsPanel);
        initDataTableAndEntity(teacherTable, "Teacher");
    }

    @Override
    public Widget asWidget() {
        return widget;
    }

    @Override
    public FlexTable getTeacherTable() {
        return teacherTable;
    }

    public Button getSelectFieldsButton() {
        return selectFieldsButton;
    }

    @Override
    public void setTeacherTableFromMap(List<LinkedHashMap<String, String>> teacherMaps) {
    
        setTableFromMap(teacherMaps);
    }
}