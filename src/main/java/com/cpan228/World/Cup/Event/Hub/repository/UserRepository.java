package com.cpan228.World.Cup.Event.Hub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cpan228.World.Cup.Event.Hub.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
}