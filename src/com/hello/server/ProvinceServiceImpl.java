package com.hello.server;

import com.google.gwt.user.server.rpc.RemoteServiceServlet;
import com.hello.shared.rpc.ProvinceService;
import com.hello.shared.model.Province;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;

public class ProvinceServiceImpl extends RemoteServiceServlet implements ProvinceService {
	private static final long serialVersionUID = 1L;
    @Override
    public Province getProvinceById(String idProvince) {
        try (MongoClient mongoClient = MongoUtil.createClient()) {
            MongoDatabase db = MongoUtil.getDatabase(mongoClient);
            MongoCollection<Document> collection = db.getCollection("Province");
            Document doc = collection.find(new Document("idProvince", idProvince)).first();
            if (doc != null) {
                String id = doc.getString("idProvince");
                String name = doc.getString("nameProvince");
                return new Province(id, name);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Province> getAllProvinces() {
        List<Province> provinces = new ArrayList<>();
        try (MongoClient mongoClient = MongoUtil.createClient()) {
            MongoDatabase db = MongoUtil.getDatabase(mongoClient);
            MongoCollection<Document> collection = db.getCollection("Province");
            for (Document doc : collection.find()) {
                String id = doc.getString("idProvince");
                String name = doc.getString("nameProvince");
                provinces.add(new Province(id, name));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return provinces;
    }
}