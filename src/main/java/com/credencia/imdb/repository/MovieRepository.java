package com.credencia.imdb.repository;

import com.credencia.imdb.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
    List<Movie> findByGenres_NameIgnoreCaseOrderByRatingDesc(String name);
    List<Movie> findTop10ByRatingIsNotNullOrderByRatingDescNameAsc();
    List<Movie> findByRatingIsNullOrderByNameAsc();
    List<Movie> findByNameContainingIgnoreCaseOrderByNameAsc(String name);
    List<Movie> findDistinctByDirectors_FirstNameIgnoreCaseAndDirectors_LastNameIgnoreCaseOrderByYearAsc(
            String firstName, String lastName);
}
