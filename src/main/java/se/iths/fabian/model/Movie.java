package se.iths.fabian.model;

import lombok.Getter;
import lombok.Setter;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class Movie {
    public static final String ID = "_id";
    public static final String TITLE = "title";
    public static final String YEAR = "year";
    public static final String GENRES = "genres";

    private ObjectId id;
    private String title;
    private int year;
    private List<Genre> genres;

    public Movie(String title, int year, List<Genre> genres) {
        this.title = title;
        this.year = year;
        this.genres = genres;
    }

    public Movie(ObjectId id, String title, int year, List<Genre> genres) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.genres = genres;
    }

    public Movie() {
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", title='" + title + "'" +
                ", year=" + year +
                '}';
    }

    public Document toDocument() {
        List<Document> genreDocs = new ArrayList<>();
        if (this.genres != null) {
            // Streams API
            genreDocs = this.genres.stream()
                    .map(Genre::toDocument)
                    .toList();
        }

        Document doc = new Document()
                .append(TITLE, this.title)
                .append(GENRES, genreDocs)
                .append(YEAR, this.year);
        if (this.id != null) {
            doc.append(ID, this.id);
        }

        return doc;
    }

    public static Movie fromDocument(Document document) {
        Movie movie = new Movie();
        movie.setId(document.getObjectId(ID));
        movie.setTitle(document.getString(TITLE));
        movie.setYear(document.getInteger(YEAR));
        List<Document> genres = document.getList(GENRES, Document.class);
        List<Genre> genresJava = new ArrayList<>();
        if (genres != null) {
            genresJava = genres.stream()
                    .map(Genre::fromDocument)
                    .toList();
        }

        movie.setGenres(genresJava);
        return movie;
    }
}
