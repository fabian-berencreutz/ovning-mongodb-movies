package se.iths.fabian.service;

import se.iths.fabian.model.Genre;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GenreService {

    private static final Map<String, Genre> AVAILABLE_GENRES;

    static {
        Map<String, Genre> genres = new HashMap<>();
        genres.put("Action", new Genre("Action", "Action-packed movies"));
        genres.put("Adventure", new Genre("Adventure", "Movies with exciting journeys"));
        genres.put("Comedy", new Genre("Comedy", "Humorous movies"));
        genres.put("Drama", new Genre("Drama", "Serious, character-driven movies"));
        genres.put("Fantasy", new Genre("Fantasy", "Movies with mythical elements"));
        genres.put("Horror", new Genre("Horror", "Scary movies"));
        genres.put("Sci-Fi", new Genre("Sci-Fi", "Science Fiction movies"));
        genres.put("Thriller", new Genre("Thriller", "Suspenseful movies"));
        AVAILABLE_GENRES = Collections.unmodifiableMap(genres);
    }

    public static List<Genre> getAllGenres() {
        return AVAILABLE_GENRES.values().stream().toList();
    }

    public static Genre getGenreByName(String name) {
        return AVAILABLE_GENRES.get(name);
    }

    public static List<Genre> getGenresByNames(String... names) {
        return List.of(names).stream()
                .map(GenreService::getGenreByName)
                .filter(java.util.Objects::nonNull)
                .toList();
    }
}
