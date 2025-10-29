package com.hello.server;

import com.google.gwt.user.server.rpc.RemoteServiceServlet;
import com.hello.shared.rpc.StudentService;
import com.hello.shared.model.Student;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl extends RemoteServiceServlet implements StudentService {
	private static final long serialVersionUID = 1L;
    @Override
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        try (MongoClient mongoClient = MongoUtil.createClient()) {
            MongoDatabase db = MongoUtil.getDatabase(mongoClient);
            MongoCollection<Document> collection = db.getCollection("Student");
            for (Document doc : collection.find()) {
                int id = doc.getInteger("stt",0);
                String mssv = doc.getString("mssv");
                String name = doc.getString("name");
                String sex = doc.getString("sex");
                String idProvince = doc.getString("idProvince");
                students.add(new Student(id, mssv, name, sex, idProvince));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return students;
    }
}