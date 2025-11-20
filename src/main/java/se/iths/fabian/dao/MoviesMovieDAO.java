package se.iths.fabian.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.BsonValue;
import org.bson.Document;
import org.bson.conversions.Bson;
import se.iths.fabian.MovieDAO;
import se.iths.fabian.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MoviesMovieDAO implements MovieDAO {
    private final MongoCollection<Document> collection;

    public MoviesMovieDAO(MongoCollection<Document> collection) {
        this.collection = collection;
    }

    @Override
    public void insert(Movie movie) {
        Document doc = movie.toDocument();
        InsertOneResult result = collection.insertOne(doc);

        if (result.wasAcknowledged()) {
            BsonValue insertedId = result.getInsertedId();
            System.out.println("Insatt dokument med ID: " + insertedId);
        } else {
            System.out.println("Insättning misslyckades.");
        }
    }

    @Override
    public List<Movie> findAll() {
        List<Document> documents = collection.find().into(new ArrayList<>());
        List<Movie> movies = documents.stream()
                .map(Movie::fromDocument)
                .toList();

        for (Movie movie : movies) {
            System.out.println(movie.toString());
        }
        return movies;
    }

    @Override
    public Movie findByTitle(String title) {
        Bson filter = Filters.eq(Movie.TITLE, title);
        Document document = collection.find(filter).first();
        if (document != null) {
            Movie movie = Movie.fromDocument(document);
            System.out.println(movie.toString());
            return movie;
        }
        System.out.println("Ingen film hittades med titeln: " + title);
        return null;
    }

    @Override
    public void updateTitle(String oldTitle, String updatedTitle) {
        Bson filter = Filters.eq(Movie.TITLE, oldTitle);
        Bson update = Updates.set(Movie.TITLE, updatedTitle);
        UpdateResult result = collection.updateOne(filter, update);

        if (result.wasAcknowledged()) {
            System.out.println("Antal dokument uppdaterade: " + result.getModifiedCount());
        } else {
            System.out.println("Uppdateringen bekräftades inte av servern.");
        }
    }

    @Override
    public void updateYear(String title, int year) {
        Bson filter = Filters.eq(Movie.TITLE, title);
        Bson update = Updates.set(Movie.YEAR, year);
        UpdateResult result = collection.updateOne(filter, update);

        if (result.wasAcknowledged()) {
            System.out.println("Antal dokument uppdaterade: " + result.getModifiedCount());
        } else {
            System.out.println("Uppdateringen bekräftades inte av servern.");
        }
    }

    @Override
    public void deleteByTitle(String title) {
        Bson filter = Filters.eq(Movie.TITLE, title);
        DeleteResult result = collection.deleteOne(filter);
        if (result.wasAcknowledged()) {
            System.out.println("Antal dokument raderade: " + result.getDeletedCount());
        } else {
            System.out.println("Raderingen bekräftades inte av servern.");
        }
    }

    @Override
    public void deleteOlderThanYear(int year) {
        Bson filter = Filters.lt(Movie.YEAR, year);
        DeleteResult result = collection.deleteMany(filter);
        if (result.wasAcknowledged()) {
            System.out.println("Antal dokument raderade: " + result.getDeletedCount());
        } else {
            System.out.println("Raderingen bekräftades inte av servern.");
        }
    }
}