package com.bookstore.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookstore.entity.UserEntity;

public interface UserRepository extends JpaRepository <UserEntity , Long>{

    Optional<UserEntity> findByEmail(String email);

}
