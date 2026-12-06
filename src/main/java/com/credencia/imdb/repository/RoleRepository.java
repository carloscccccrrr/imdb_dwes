package com.credencia.imdb.repository;

import com.credencia.imdb.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    List<Role> findByMovie_IdOrderByActor_LastNameAscActor_FirstNameAsc(Integer movieId);
    List<Role> findByActor_IdOrderByMovie_YearAsc(Integer actorId);
    boolean existsByActor_IdAndMovie_Id(Integer actorId, Integer movieId);
    long countByActor_Id(Integer actorId);
}
