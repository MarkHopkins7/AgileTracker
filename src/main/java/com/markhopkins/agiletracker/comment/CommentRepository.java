package com.markhopkins.agiletracker.comment;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    @EntityGraph(attributePaths = {"issue", "author"})
    @Query("SELECT c FROM Comment c WHERE c.isDeleted = false AND c.id = :id")
    public Optional<Comment> findCommentById(Long id);

    @EntityGraph(attributePaths = {"issue", "author"})
    @Query("SELECT c FROM Comment c WHERE c.isDeleted = false AND c.issue.id = :issueId ORDER BY c.createdAt")
    public List<Comment> findCommentsByIssueId(Long issueId);
}
