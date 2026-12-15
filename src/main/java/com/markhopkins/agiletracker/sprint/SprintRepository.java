package com.markhopkins.agiletracker.sprint;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SprintRepository extends JpaRepository<Sprint, Long> {
    
    boolean existsByProjectIdAndIsDeletedFalse(Long projectId);

    @EntityGraph(attributePaths = {"project", "project.owner"})
     @Query("SELECT s FROM Sprint s WHERE s.isDeleted = false")
    List<Sprint> findAllActive();

    @EntityGraph(attributePaths = {"project", "project.owner"})
    @Query("SELECT s FROM Sprint s WHERE s.isDeleted = false AND LOWER(s.name) LIKE LOWER(CONCAT('%',:keyword,'%'))")
    List<Sprint> findSprintsByKeyword(@Param(value = "keyword") String keyword);

    @EntityGraph(attributePaths = {"project", "project.owner"})
    @Query("SELECT s FROM Sprint s WHERE s.isDeleted = false AND s.id = :id")
    Optional<Sprint> findSprintById(@Param("id") Long id);

    boolean existsByIdAndIsDeletedFalse(Long id);
}
