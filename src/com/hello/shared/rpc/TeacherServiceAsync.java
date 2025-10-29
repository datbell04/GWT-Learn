package com.hello.shared.rpc;

import com.google.gwt.user.client.rpc.AsyncCallback;
import com.hello.shared.model.Teacher;

import java.util.List;

public interface TeacherServiceAsync {
	void getAllTeachers(AsyncCallback<List<Teacher>> callback);
}
