package se.iths.fabian;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import se.iths.fabian.dao.MoviesMovieDAO;
import se.iths.fabian.model.Genre;
import se.iths.fabian.model.Movie;
import se.iths.fabian.service.GenreService;

import java.util.List;

public class Main {
    private static final String DATABASE_NAME = "movies_db";
    private static final String COLLECTION_NAME = "movies";
    private static final String URI = "mongodb+srv://fabber:test123@testcluster.q4lleyp.mongodb.net/?appName=testCluster";

    public static void main(String[] args) {


        try (MongoClient client = MongoClients.create(URI)) {
            MongoDatabase db = client.getDatabase(DATABASE_NAME);
            MongoCollection<Document> collection = db.getCollection(COLLECTION_NAME);

            MovieDAO movieDAO = new MoviesMovieDAO(collection);

            List<Genre> genresForDune = GenreService.getGenresByNames("Action", "Sci-Fi");
            Movie newMovie1 = new Movie("Dune", 2021, genresForDune);
            movieDAO.insert(newMovie1);

            List<Genre> genresForStarWars = GenreService.getGenresByNames("Sci-Fi", "Adventure");
            Movie newMovie2 = new Movie("Star Wars", 1977, genresForStarWars);
            movieDAO.insert(newMovie2);

            Movie foundMovie = movieDAO.findByTitle("Star Wars");
            if (foundMovie != null) {
                System.out.println("Found movie: " + foundMovie);
            }

            movieDAO.updateTitle("Dune", "Dune: Part One");
            movieDAO.updateYear("Dune: Part One", 2024);

            System.out.println("\nAll movies after operations:");
            movieDAO.findAll();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}