package com.markhopkins.agiletracker.issue;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IssueRepository extends JpaRepository<Issue,Long>{
    @EntityGraph(attributePaths = {"project","reporter","owner","assignee","sprint"})
    @Query("SELECT i FROM Issue i WHERE i.isDeleted = false")
    List<Issue> findAllActive();

    @EntityGraph(attributePaths = {"project","reporter","owner","assignee","sprint"})
    @Query("SELECT i FROM Issue i WHERE i.isDeleted = false AND i.id = :id")
    Optional<Issue> findIssueById(@Param("id") Long id);

    @EntityGraph(attributePaths = {"project","reporter","owner","assignee","sprint"})
    @Query("SELECT i FROM Issue i WHERE i.isDeleted = false AND i.sprint.id = :sprintId")
    List<Issue> findIssuesBySprintId(@Param("sprintId") Long sprintId);
}
