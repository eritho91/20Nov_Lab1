package se.iths.erik.lab1;

import org.bson.Document;

import java.util.List;

public interface MongoDAOInterface {
    void insert(String title, int year);
    void remove(String title);
    List<Document> findAll();
}
