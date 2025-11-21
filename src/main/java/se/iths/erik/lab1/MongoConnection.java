package se.iths.erik.lab1;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoConnection {
    static String uri = "mongodb+srv://eritho:greenorange@cluster0.pjs365r.mongodb.net/?appName=Cluster0";

    static MongoCollection<Document> getCollection(){
        MongoClient client = MongoClients.create(uri);
        MongoDatabase database = client.getDatabase("test_db");
        return database.getCollection("movies");
    }
}
