package com.credencia.imdb.repository;

import com.credencia.imdb.model.MovieList;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MovieListRepository extends JpaRepository<MovieList, Long> {
    Optional<MovieList> findByUser_IdAndName(Long userId, String name);
}
