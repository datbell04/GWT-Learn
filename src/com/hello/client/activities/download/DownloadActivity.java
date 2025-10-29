package com.hello.client.activities.download;

import com.google.gwt.event.shared.EventBus;
import com.google.gwt.place.shared.Place;
import com.google.gwt.user.client.ui.AcceptsOneWidget;
import com.hello.client.activities.ClientFactory;
import com.hello.shared.model.Student;
import com.hello.shared.rpc.StudentService;
import com.hello.shared.rpc.StudentServiceAsync;
import com.google.gwt.core.client.GWT;
import com.google.gwt.user.client.Window;
import com.google.gwt.user.client.rpc.AsyncCallback;
import com.google.gwt.event.dom.client.ClickHandler;
import com.google.gwt.event.dom.client.ClickEvent;
import com.hello.client.activities.basic.BasicActivity;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import com.hello.shared.model.Subject;
import com.hello.shared.model.Province;
import com.hello.shared.rpc.ProvinceService;
import com.hello.shared.rpc.ProvinceServiceAsync;
import com.google.gwt.dom.client.Element;
import com.google.gwt.user.client.ui.CheckBox;
import com.google.gwt.user.client.ui.VerticalPanel;
import com.hello.shared.rpc.ReflectionService;
import com.hello.shared.rpc.ReflectionServiceAsync;

public class DownloadActivity extends BasicActivity {

    private DownloadView view;
    private StudentServiceAsync studentService = GWT.create(StudentService.class);
    private ProvinceServiceAsync provinceService = GWT.create(ProvinceService.class);
    private ReflectionServiceAsync reflectionService = GWT.create(ReflectionService.class);

    // Thêm biến cache dữ liệu sinh viên
    private List<Student> cachedStudents = new ArrayList<>();
    private List<LinkedHashMap<String, String>> cachedStudentMaps = new ArrayList<>();

    // FLAGS to avoid adding handlers multiple times
    private boolean handlersAttached = false;
    private boolean fileUploadListenerAttached = false;
    private boolean checkboxHandlersAttached = false;

    public DownloadActivity(ClientFactory clientFactory, Place place) {
        super(clientFactory, place);
        view = clientFactory.getDownloadView();
    }

    @Override
    public void start(AcceptsOneWidget panel, EventBus eventBus) {
        panel.setWidget(view.asWidget());
        view.getFieldsPanel().setVisible(false);

        reflectionService.getFieldNames("Student", new AsyncCallback<List<String>>() {
            @Override
            public void onFailure(Throwable caught) {
                Window.alert("Không lấy được danh sách trường!");
            }
            @Override
            public void onSuccess(List<String> fieldNames) {
                view.showFieldsCheckboxes(fieldNames);
                loadStudents();

                // chỉ add value change handler cho checkboxes 1 lần
                if (!checkboxHandlersAttached) {
                    if (view.getFieldsPanel() != null && view.getFieldsPanel().getWidget() instanceof VerticalPanel) {
                        VerticalPanel fieldsPanel = (VerticalPanel) view.getFieldsPanel().getWidget();
                        for (int i = 0; i < fieldsPanel.getWidgetCount(); i++) {
                            if (fieldsPanel.getWidget(i) instanceof CheckBox) {
                                ((CheckBox) fieldsPanel.getWidget(i)).addValueChangeHandler(e -> {
                                    view.setStudentTableFromMap(cachedStudentMaps);
                                });
                            }
                        }
                    }
                    checkboxHandlersAttached = true;
                }
            }
        });

        // chỉ attach click handlers 1 lần
        if (!handlersAttached) {
            view.getDownloadExcelButton().addClickHandler(new ClickHandler() {
                @Override
                public void onClick(ClickEvent event) {
                    exportTableToExcel();
                }
            });

            view.getDownloadFullExcelButton().addClickHandler(new ClickHandler() {
                @Override
                public void onClick(ClickEvent event) {
                    exportFullTableToExcel();
                }
            });

            view.getWroteExcelButton().addClickHandler(new ClickHandler() {
                @Override
                public void onClick(ClickEvent event) {
                    view.getExcelFileUpload().getElement().<com.google.gwt.dom.client.InputElement>cast().click();
                }
            });

            view.getSelectFieldsButton().addClickHandler(new ClickHandler() {
                @Override
                public void onClick(ClickEvent event) {
                    boolean visible = view.getFieldsPanel().isVisible();
                    view.getFieldsPanel().setVisible(!visible);
                }
            });

            handlersAttached = true;
        }

        // chỉ add file upload change listener 1 lần
        if (!fileUploadListenerAttached) {
            addFileUploadChangeListener(view.getExcelFileUpload().getElement());
            fileUploadListenerAttached = true;
        }
    }

    // Chỉ tải dữ liệu một lần, lưu vào cache
    private void loadStudents() {
        if (!cachedStudentMaps.isEmpty() && !cachedStudents.isEmpty()) {
            view.setStudentTableFromMap(cachedStudentMaps);
            return;
        }
        studentService.getAllStudents(new AsyncCallback<List<Student>>() {
            @Override
            public void onFailure(Throwable caught) {
                Window.alert("Lỗi tải danh sách sinh viên!");
            }

            @Override
            public void onSuccess(List<Student> result) {
                cachedStudents = result;
                cachedStudentMaps.clear();
                for (Student s : result) {
                    cachedStudentMaps.add(s.toMap());
                }
                view.setStudentTableFromMap(cachedStudentMaps);
            }
        });
    }

    // Nút 1
    private native void exportTableToExcel() /*-{
        var table = $doc.querySelector('.table-bordered');
        if (!table) return;
        var wb = $wnd.XLSX.utils.table_to_book(table, {sheet:"Students"});
        $wnd.XLSX.writeFile(wb, "students.xlsx");
    }-*/;

    private interface StudentRowsCallback {
        void onRowsReady(List<String[]> rows);
    }

    private void buildStudentRows(final List<Student> students, final boolean includeProvinceId, final StudentRowsCallback callback) {
        final List<String[]> rows = new ArrayList<>();
        if (includeProvinceId) {
            rows.add(new String[]{"STT", "MSSV", "Họ tên", "Giới tính", "Mã Tỉnh", "Tên Tỉnh"});
        } else {
            rows.add(new String[]{"STT", "MSSV", "Họ tên", "Tên Tỉnh"});
        }
        final String[][] dataRows = new String[students.size()][];
        final int[] counter = {0};
        final java.util.Map<String, String> provinceCache = new java.util.HashMap<>();

        for (int i = 0; i < students.size(); i++) {
            final Student s = students.get(i);
            final int idx = i;
            final String provinceId = s.getIdProvince();

            if (provinceCache.containsKey(provinceId)) {
                fillRow(s, provinceCache.get(provinceId), idx, includeProvinceId, dataRows, counter, students.size(), rows, callback);
            } else {
                provinceService.getProvinceById(provinceId, new AsyncCallback<Province>() {
                    @Override
                    public void onFailure(Throwable caught) {
                        fillRow(s, "", idx, includeProvinceId, dataRows, counter, students.size(), rows, callback);
                    }
                    @Override
                    public void onSuccess(Province province) {
                        String nameProvince = province != null ? province.getNameProvince() : "";
                        provinceCache.put(provinceId, nameProvince);
                        fillRow(s, nameProvince, idx, includeProvinceId, dataRows, counter, students.size(), rows, callback);
                    }
                });
            }
        }
    }

    private void fillRow(Student s, String provinceName, int idx, boolean includeProvinceId, String[][] dataRows,
                         int[] counter, int total, List<String[]> rows, StudentRowsCallback callback) {
        if (includeProvinceId) {
            dataRows[idx] = new String[]{
                String.valueOf(s.getStt()), s.getMssv(), s.getName(), s.getSex(),
                s.getIdProvince(), provinceName
            };
        } else {
            dataRows[idx] = new String[]{
                String.valueOf(s.getStt()), s.getMssv(), s.getName(), provinceName
            };
        }
        counter[0]++;
        if (counter[0] == total) {
            for (String[] row : dataRows) rows.add(row);
            callback.onRowsReady(rows);
        }
    }

    private void exportFullTableToExcel() {
        // Sử dụng cachedStudents thay vì gọi lại RPC
        buildStudentRows(cachedStudents, true, new StudentRowsCallback() {
            @Override
            public void onRowsReady(List<String[]> rows) {
                exportFullRowsToExcel(rows);
            }
        });
    }

    private native void exportFullRowsToExcel(List<String[]> rows) /*-{
        var jsRows = [];
        for (var i = 0; i < rows.@java.util.List::size()(); i++) {
            var arr = rows.@java.util.List::get(I)(i);
            var jsArr = [];
            for (var j = 0; j < arr.length; j++) {
                jsArr.push(arr[j]);
            }
            jsRows.push(jsArr);
        }
        var ws = $wnd.XLSX.utils.aoa_to_sheet(jsRows);
        var wb = $wnd.XLSX.utils.book_new();
        $wnd.XLSX.utils.book_append_sheet(wb, ws, "StudentsFull");
        $wnd.XLSX.writeFile(wb, "students_full.xlsx");
    }-*/;

    private void handleExcelFileSelected() {
        // Sử dụng cachedStudents thay vì gọi lại RPC
        if (cachedStudents == null || cachedStudents.isEmpty()) {
            Window.alert("Không có dữ liệu sinh viên!");
            return;
        }
        buildStudentRows(cachedStudents, false, new StudentRowsCallback() {
            @Override
            public void onRowsReady(List<String[]> rows) {
                exportRowsToSelectedExcel(view.getExcelFileUpload().getElement(), rows);
            }
        });
    }

    private native void exportRowsToSelectedExcel(Element fileInput, List<String[]> rows) /*-{
        var files = fileInput.files;
        if (!files || files.length === 0) {
            $wnd.alert("Vui lòng chọn file Excel!");
            return;
        }
        var file = files[0];
        var reader = new FileReader();
        reader.onload = function(e) {
            var data = e.target.result;
            var workbook = $wnd.XLSX.read(data, {type: 'binary'});
            var sheetName = workbook.SheetNames[0];
            var ws = workbook.Sheets[sheetName];

            var jsRows = [];
            for (var i = 0; i < rows.@java.util.List::size()(); i++) {
                var arr = rows.@java.util.List::get(I)(i);
                var jsArr = [];
                for (var j = 0; j < arr.length; j++) {
                    jsArr.push(arr[j]);
                }
                jsRows.push(jsArr);
            }

            for (var r = 1; r < jsRows.length; r++) {
                for (var c = 0; c < jsRows[r].length; c++) {
                    var cellRef = $wnd.XLSX.utils.encode_cell({r: r+2, c: c});
                    ws[cellRef] = { t: 's', v: jsRows[r][c] };
                }
            }

            var range = $wnd.XLSX.utils.decode_range(ws['!ref']);
            range.e.r = Math.max(range.e.r, jsRows.length + 3);
            range.e.c = Math.max(range.e.c, jsRows[0].length - 1);
            ws['!ref'] = $wnd.XLSX.utils.encode_range(range);

            $wnd.XLSX.writeFile(workbook, "updated_" + file.name);
        };
        reader.readAsBinaryString(file);
    }-*/;

    private native void addFileUploadChangeListener(com.google.gwt.dom.client.Element fileInput) /*-{
        var that = this;
        fileInput.onchange = function() {
            that.@com.hello.client.activities.download.DownloadActivity::handleExcelFileSelected()();
        };
    }-*/;

    @Override
    protected void onSubjectSelected(Subject subject) {
        // Không cần xử lý gì ở đây cho DownloadActivity
    }
}