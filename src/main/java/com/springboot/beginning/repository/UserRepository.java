package com.springboot.beginning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.springboot.beginning.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

}