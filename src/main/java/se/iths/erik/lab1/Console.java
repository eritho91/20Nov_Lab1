package se.iths.erik.lab1;

import org.bson.Document;

import java.util.Scanner;

public class Console {
    MongoDAO mongoDao = new MongoDAO(MongoConnection.getCollection());
    Scanner sc = new Scanner(System.in);
    boolean onOff = true;

    public void mainMenu(){
        while(onOff){
            System.out.println("""
                1. Hämta filmer från databasen
                2. Lägg till film
                3. Ta bort film
                4. Avsluta""");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1->printMovies();
                case 2->addMovie();
                case 3->deleteMovie();
                case 4->onOff = false;
                default->System.out.println("Ogiltigt val");
            }
        }
    }

    public void printMovies(){
        for(Document doc : mongoDao.findAll()){
            String title = doc.getString("title");
            int year = doc.getInteger("year");

            System.out.println(title + " (" + year + ")");
        }
        System.out.println();
    }

    public void addMovie(){
        System.out.print("Titel: ");
        String title = sc.nextLine();
        System.out.print("År: ");
        int year = sc.nextInt();
        sc.nextLine();
        mongoDao.insert(title, year);
    }

    public void deleteMovie(){
        boolean found = false;
        System.out.println("Titel: ");
        String title = sc.nextLine();
        for(Document doc : mongoDao.findAll()){
            found = true;
            if(doc.getString("title").equals(title)){
                mongoDao.remove(title);
            }
        }
        if(!found){
            System.out.println("Filmen hittades inte...");
        }
    }
}
