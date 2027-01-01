package com.practice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByUserNameAndIsActiveTrue(String userName);

    boolean existsByUserNameAndIsActiveTrue(String userName);
}
