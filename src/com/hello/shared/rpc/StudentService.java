package com.hello.shared.rpc;
import com.google.gwt.user.client.rpc.RemoteService;
import com.google.gwt.user.client.rpc.RemoteServiceRelativePath;
import com.hello.shared.model.Student;
import java.util.List;

@RemoteServiceRelativePath("student")
public interface StudentService extends RemoteService {
	List<Student>getAllStudents();
}
