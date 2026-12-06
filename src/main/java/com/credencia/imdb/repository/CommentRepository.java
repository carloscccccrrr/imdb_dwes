package com.credencia.imdb.repository;

import com.credencia.imdb.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByUser_IdAndMovie_Id(Long userId, Integer movieId);
    long countByMovie_Id(Integer movieId);
    boolean existsByUser_IdAndMovie_Id(Long userId, Integer movieId);
}