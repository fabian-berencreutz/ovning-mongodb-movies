package se.iths.fabian.model;

import lombok.Getter;
import lombok.Setter;
import org.bson.Document;

@Setter
@Getter
public class Genre {
    private static final String NAME = "name";
    private static final String DESCRIPTION = "description";

    private String name;
    private String description;

    public Genre(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Genre() {
    }

    public Document toDocument() {
        Document doc = new Document();
        doc.append(NAME, this.name);
        doc.append(DESCRIPTION, this.description);
        return doc;
    }

    public static Genre fromDocument(Document doc) {
        Genre genre = new Genre();
        genre.setDescription(doc.getString(DESCRIPTION));
        genre.setName(doc.getString(NAME));
        return genre;
    }
}
