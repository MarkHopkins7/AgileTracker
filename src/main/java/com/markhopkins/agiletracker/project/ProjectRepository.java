package com.markhopkins.agiletracker.project;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    Boolean existsByOwnerIdAndIsDeletedFalse(Long ownerId);

    @EntityGraph(attributePaths = "owner")
    @Query("SELECT p FROM Project p WHERE p.isDeleted = false AND p.owner.id = :id and p.owner.isDeleted = false")
    List<Project> findAllByOwnerId(@Param("id") Long id);

    @EntityGraph(attributePaths = "owner")
    @Query("SELECT p FROM Project p WHERE p.isDeleted = false and LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Project> findProjectsByKeyword(@Param("keyword") String keyword);

    @EntityGraph(attributePaths = "owner")
    @Query("SELECT p FROM Project p WHERE p.isDeleted = false")
    List<Project> findAllActive();

    @EntityGraph(attributePaths = "owner")
    @Query("SELECT p FROM Project p WHERE p.isDeleted = false AND p.id = :id")
    Optional<Project> findProjectById(@Param("id") Long id);
}
