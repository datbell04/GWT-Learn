package com.hello.shared.rpc;

import com.google.gwt.user.client.rpc.AsyncCallback;
import com.hello.shared.model.Student;
import java.util.List;

public interface StudentServiceAsync {
	void getAllStudents(AsyncCallback<List<Student>> callback);
}
