package com.safar.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.safar.entities.State;

public interface StateRepository extends JpaRepository<State, Integer> {

    Optional<State> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);
}