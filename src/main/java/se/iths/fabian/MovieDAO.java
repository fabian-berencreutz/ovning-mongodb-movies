package se.iths.fabian;

import se.iths.fabian.model.Movie;

import java.util.List;

public interface MovieDAO {
    void insert(Movie movie);

    List<Movie> findAll();

    Movie findByTitle(String title);

    void updateTitle(String oldTitle, String updatedTitle);

    void updateYear(String title, int year);

    void deleteByTitle(String title);

    void deleteOlderThanYear(int year);
}
