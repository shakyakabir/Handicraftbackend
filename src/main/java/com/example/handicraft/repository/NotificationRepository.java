package com.example.handicraft.repository;

import com.example.handicraft.model.NotifyingTable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<NotifyingTable,Long> {
    List<NotifyingTable> findByCustomQuote_User_Id(Long userId);
}
