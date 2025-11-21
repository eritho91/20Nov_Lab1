package se.iths.erik.lab1;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class MongoDAO implements MongoDAOInterface {
    MongoCollection<Document> collection;

    public MongoDAO(MongoCollection<Document> mongoCollection) {
        this.collection = mongoCollection;
    }

    @Override
    public void insert(String title, int year) {
        Document movie = new Document()
                .append("title", title)
                .append("year", year);

        collection.insertOne(movie);
        System.out.println("Klart!");
    }

    @Override
    public void remove(String title){
        collection.deleteOne(new Document("title", title));
    }

    @Override
    public List<Document> findAll() {
        FindIterable<Document> allDocs = collection.find();
        List<Document> documents = new ArrayList<>();
        for (Document document : allDocs) {
            documents.add(document);
        }
        return documents;
    }
}
