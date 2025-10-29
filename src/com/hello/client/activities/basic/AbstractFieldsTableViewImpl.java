package com.hello.client.activities.basic;

import com.google.gwt.user.client.ui.CheckBox;
import com.google.gwt.user.client.ui.VerticalPanel;
import com.google.gwt.user.client.ui.SimplePanel;
import com.google.gwt.user.client.ui.FlexTable;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import com.hello.shared.model.Student;
import com.hello.shared.model.Teacher;

public abstract class AbstractFieldsTableViewImpl extends BasicViewImpl {
    protected VerticalPanel fieldsCheckboxPanel = new VerticalPanel();
    protected List<CheckBox> fieldCheckboxes = new ArrayList<>();
    protected SimplePanel fieldsPanel;

   
    protected FlexTable dataTable;
    protected String entityName;

    public AbstractFieldsTableViewImpl() {
        super();
    }

    protected void initFieldsPanel(SimplePanel fieldsPanel) {
        this.fieldsPanel = fieldsPanel;
        fieldsPanel.setWidget(fieldsCheckboxPanel);
        fieldsPanel.setVisible(false);
    }

    protected void initDataTableAndEntity(FlexTable dataTable, String entityName) {
        this.dataTable = dataTable;
        this.entityName = entityName;
    }

    public List<String> getSelectedFields() {
        List<String> fields = new ArrayList<>();
        for (CheckBox cb : fieldCheckboxes) {
            if (cb.getValue()) {
                String code = cb.getElement().getPropertyString("fieldCode");
                if (code == null || code.isEmpty()) {
                    code = cb.getText();
                }
                fields.add(code);
            }
        }
        return fields;
    }

    
    private String getLabel(String code) {
        if ("Student".equals(entityName)) {
            return Student.getFieldLabels().getOrDefault(code, code);
        } else if ("Teacher".equals(entityName)) {
            return Teacher.getFieldLabels().getOrDefault(code, code);
        }
        return code;
    }

    public void showFieldsCheckboxes(List<String> fieldNames) {
        fieldsCheckboxPanel.clear();
        fieldCheckboxes.clear();
        for (String code : fieldNames) {
            String label = getLabel(code);
            CheckBox cb = new CheckBox(label);
            cb.getElement().setPropertyString("fieldCode", code);
            cb.setValue(true);
            fieldsCheckboxPanel.add(cb);
            fieldCheckboxes.add(cb);
        }
        if (fieldsPanel != null) {
            fieldsPanel.setWidget(fieldsCheckboxPanel);
        }
    }

    public void setTableFromMap(List<LinkedHashMap<String, String>> maps) {
        if (dataTable == null) return;
        dataTable.removeAllRows();
        List<String> fields = getSelectedFields();
        int col = 0;
        // Header
        for (String code : fields) {
            String label = getLabel(code);
            dataTable.setText(0, col++, label);
        }
        // Data
        for (int i = 0; i < maps.size(); i++) {
            LinkedHashMap<String, String> map = maps.get(i);
            col = 0;
            for (String code : fields) {
                dataTable.setText(i + 1, col++, map.getOrDefault(code, ""));
            }
        }
    }

    public SimplePanel getFieldsPanel() {
        return fieldsPanel;
    }
}