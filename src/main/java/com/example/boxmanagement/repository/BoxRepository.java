package com.example.boxmanagement.repository;

import com.example.boxmanagement.model.Box;
import com.example.boxmanagement.enums.BoxState;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoxRepository extends JpaRepository<Box, Long> {
    List<Box> findByState(BoxState state);
}
