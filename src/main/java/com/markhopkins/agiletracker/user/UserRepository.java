package com.markhopkins.agiletracker.user;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User,Long>{
    Boolean existsByEmail(String email);

    @Query("SELECT u FROM User u WHERE u.isDeleted = false AND LOWER(u.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<User> findUsersByKeyword(@Param("keyword") String keyword);

    @Query("SELECT u FROM User u WHERE u.isDeleted = false ORDER BY u.name ASC")
    List<User> findAllActive();

    @Query("SELECT u FROM User u WHERE u.isDeleted = false AND u.id= :id")
    Optional<User> findUserById(@Param("id") Long id);

    @Query("SELECT u FROM User u WHERE u.email = :email")
    Optional<User> findUserByEmail(@Param("email") String email);

    boolean existsByIdAndIsDeletedFalse(Long id);
}
