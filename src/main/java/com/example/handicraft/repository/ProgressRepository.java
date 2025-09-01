package com.example.handicraft.repository;

import com.example.handicraft.model.ProgressModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProgressRepository extends JpaRepository<ProgressModel,Long> {
    List<ProgressModel> findByCustomQuoteId(Long customQuoteId);

    // Optional: fetch all progress if needed
    @Query("SELECT p FROM ProgressModel p WHERE p.customQuote.status = 'Accepted'")
    List<ProgressModel> findAllAcceptedProgress();
}
