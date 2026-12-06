package com.credencia.imdb.repository;

import com.credencia.imdb.model.Director;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DirectorRepository extends JpaRepository<Director, Integer> {
    Optional<Director> findByFirstNameIgnoreCaseAndLastNameIgnoreCase(
            String firstName, String lastName);
}