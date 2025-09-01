package com.example.handicraft.repository;

import com.example.handicraft.model.Consulation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Consulation,Long> {}

