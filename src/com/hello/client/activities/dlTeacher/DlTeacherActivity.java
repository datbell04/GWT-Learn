package com.hello.client.activities.dlTeacher;

import com.google.gwt.event.shared.EventBus;
import com.google.gwt.place.shared.Place;
import com.google.gwt.user.client.ui.AcceptsOneWidget;
import com.hello.client.activities.ClientFactory;
import com.hello.shared.model.Teacher;
import com.hello.shared.rpc.TeacherService;
import com.hello.shared.rpc.TeacherServiceAsync;
import com.google.gwt.core.client.GWT;
import com.google.gwt.user.client.Window;
import com.google.gwt.user.client.rpc.AsyncCallback;
import com.google.gwt.event.dom.client.ClickHandler;
import com.google.gwt.event.dom.client.ClickEvent;
import com.hello.client.activities.basic.BasicActivity;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import com.google.gwt.user.client.ui.CheckBox;
import com.google.gwt.user.client.ui.VerticalPanel;
import com.hello.shared.rpc.ReflectionService;
import com.hello.shared.rpc.ReflectionServiceAsync;

public class DlTeacherActivity extends BasicActivity {

    private DlTeacherView view;
    private TeacherServiceAsync teacherService = GWT.create(TeacherService.class);
    private ReflectionServiceAsync reflectionService = GWT.create(ReflectionService.class);

    private List<LinkedHashMap<String, String>> cachedTeacherMaps = new ArrayList<>();

    public DlTeacherActivity(ClientFactory clientFactory, Place place) {
        super(clientFactory, place);
        view = clientFactory.getDlTeacherView();
    }

    @Override
    public void start(AcceptsOneWidget panel, EventBus eventBus) {
        panel.setWidget(view.asWidget());
        view.getFieldsPanel().setVisible(false);

        reflectionService.getFieldNames("Teacher", new AsyncCallback<List<String>>() {
            @Override
            public void onFailure(Throwable caught) {
                Window.alert("Không lấy được danh sách trường!");
            }
            @Override
            public void onSuccess(List<String> fieldNames) {
                view.showFieldsCheckboxes(fieldNames);
                loadTeachers();

                VerticalPanel fieldsPanel = (VerticalPanel) view.getFieldsPanel().getWidget();
                for (int i = 0; i < fieldsPanel.getWidgetCount(); i++) {
                    if (fieldsPanel.getWidget(i) instanceof CheckBox) {
                        ((CheckBox) fieldsPanel.getWidget(i)).addValueChangeHandler(e -> {
                            view.setTeacherTableFromMap(cachedTeacherMaps);
                        });
                    }
                }
            }
        });

        view.getSelectFieldsButton().addClickHandler(new ClickHandler() {
            @Override
            public void onClick(ClickEvent event) {
                boolean visible = view.getFieldsPanel().isVisible();
                view.getFieldsPanel().setVisible(!visible);
            }
        });
    }

    private void loadTeachers() {
        if (!cachedTeacherMaps.isEmpty()) {
            view.setTeacherTableFromMap(cachedTeacherMaps);
            return;
        }
        teacherService.getAllTeachers(new AsyncCallback<List<Teacher>>() {
            @Override
            public void onFailure(Throwable caught) {
                Window.alert("Lỗi tải danh sách giáo viên!");
            }

            @Override
            public void onSuccess(List<Teacher> result) {
                cachedTeacherMaps.clear();
                for (Teacher t : result) {
                    cachedTeacherMaps.add(t.toMap());
                }
                view.setTeacherTableFromMap(cachedTeacherMaps);
            }
        });
    }

    @Override
    protected void onSubjectSelected(com.hello.shared.model.Subject subject) {
        // Không cần xử lý gì ở đây cho DownloadActivity
    }
}