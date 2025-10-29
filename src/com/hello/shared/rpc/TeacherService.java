package com.hello.shared.rpc;

import com.google.gwt.user.client.rpc.RemoteService;
import com.google.gwt.user.client.rpc.RemoteServiceRelativePath;
import com.hello.shared.model.Teacher;
import java.util.List;

@RemoteServiceRelativePath("teacher")
public interface TeacherService extends RemoteService {
	List<Teacher>getAllTeachers();
}
