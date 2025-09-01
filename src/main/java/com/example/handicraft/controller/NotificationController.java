package com.example.handicraft.controller;

import com.example.handicraft.model.NotifyingTable;
import com.example.handicraft.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin(origins = "http://localhost:5173")
public class NotificationController {


    @Autowired
    private NotificationRepository notificationRepository;
    @GetMapping("/notifications/{userId}")
    public ResponseEntity<List<NotifyingTable>> getUserNotifications(@PathVariable Long userId) {
        List<NotifyingTable> notifications = notificationRepository.findByCustomQuote_User_Id(userId);
        return ResponseEntity.ok(notifications);
    }

}
