package com.example.handicraft.repository;

import com.example.handicraft.model.CustomQuote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomQuoteRepository extends JpaRepository<CustomQuote,Long> {
    List<CustomQuote> findByUserId(Long userId);
    List<CustomQuote> findByStatus(String status);

}
