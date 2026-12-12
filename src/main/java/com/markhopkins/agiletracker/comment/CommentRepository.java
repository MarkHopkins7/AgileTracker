package com.markhopkins.agiletracker.comment;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    @EntityGraph(attributePaths = {"issue,user"})
    @Query("Select c from Comment c WHERE c.is_deleted = false and c.id = :id")
    public Optional<Comment> findCommentById(Long id);
}
