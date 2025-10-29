package com.hello.server;

import com.google.gwt.user.server.rpc.RemoteServiceServlet;
import com.hello.shared.rpc.TeacherService;
import com.hello.shared.model.Teacher;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class TeacherServiceImpl extends RemoteServiceServlet implements TeacherService {
	private static final long serialVersionUID = 1L;
    @Override
    public List<Teacher> getAllTeachers() {
        List<Teacher> teachers = new ArrayList<>();
        try (MongoClient mongoClient = MongoUtil.createClient()) {
            MongoDatabase db = MongoUtil.getDatabase(mongoClient);
            MongoCollection<Document> collection = db.getCollection("teacher");
            for (Document doc : collection.find()) {
                int id = doc.getInteger("stt",0);
                String name = doc.getString("name");
                String idClass = doc.getString("idClass");
                teachers.add(new Teacher(id, name, idClass));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return teachers;
    }
}