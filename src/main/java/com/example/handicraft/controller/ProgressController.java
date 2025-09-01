package com.example.handicraft.controller;

import com.example.handicraft.DTO.ProgressDTO;
import com.example.handicraft.model.CustomQuote;
import com.example.handicraft.model.Material;
import com.example.handicraft.model.ProgressModel;
import com.example.handicraft.repository.CustomQuoteRepository;
import com.example.handicraft.repository.ProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin(origins = "http://localhost:5173")
public class ProgressController {

    @Autowired
    private CustomQuoteRepository customQuoteRepository;
    @Autowired
    private ProgressRepository progressRepository;



    @GetMapping("/progress")
    public ResponseEntity<List<ProgressDTO>> getAcceptedProgress() {
        List<CustomQuote> acceptedQuotes = customQuoteRepository.findByStatus("Accepted");

        List<ProgressDTO> dtoList = acceptedQuotes.stream().map(quote -> {
            List<ProgressModel> pList = progressRepository.findByCustomQuoteId(quote.getId());

            ProgressDTO dto = new ProgressDTO();

            if (pList.isEmpty()) {
                // create initial progress if not exists
                ProgressModel progress = new ProgressModel();
                progress.setCustomQuote(quote);
                progress.setStage("Not started");
                progress.setProgressPercentage(0);
                progress.setPaidAmount(0.0);
                progress.setRemainingAmount(quote.getBudget() != null ? quote.getBudget() : 0.0);
                progressRepository.save(progress);

                dto.setId(progress.getId());
                dto.setStage(progress.getStage());
                dto.setStartDate(progress.getStartDate());
                dto.setExpectedDate(progress.getExpectedDate());
                dto.setProgressPercentage(progress.getProgressPercentage());
                dto.setPaidAmount(progress.getPaidAmount());
                dto.setRemainingAmount(progress.getRemainingAmount());
                dto.setCustomQuoteId(quote.getId());

            } else {
                // map existing progress
                ProgressModel progress = pList.get(0); // take first
                dto.setId(progress.getId());
                dto.setStage(progress.getStage());
                dto.setStartDate(progress.getStartDate());
                dto.setExpectedDate(progress.getExpectedDate());
                dto.setProgressPercentage(progress.getProgressPercentage());
                dto.setPaidAmount(progress.getPaidAmount());
                dto.setRemainingAmount(progress.getRemainingAmount());
                dto.setCustomQuoteId(progress.getCustomQuote().getId());
            }

            return dto;
        }).toList();

        return ResponseEntity.ok(dtoList);
    }
    @PostMapping("/progress")
    public ResponseEntity<ProgressDTO> addProgress(@RequestBody ProgressDTO request) {
        if (request.getCustomQuoteId() == null) {
            return ResponseEntity.badRequest().body(null);
        }

        CustomQuote existingQuote = customQuoteRepository.findById(request.getCustomQuoteId())
                .orElseThrow(() -> new RuntimeException("CustomQuote not found"));

        ProgressModel progress = new ProgressModel();
        progress.setStage(request.getStage());
        progress.setStartDate(request.getStartDate());
        progress.setExpectedDate(request.getExpectedDate());
        progress.setProgressPercentage(request.getProgressPercentage());
        progress.setPaidAmount(request.getPaidAmount());
        progress.setRemainingAmount(request.getRemainingAmount());
        progress.setCustomQuote(existingQuote);

        ProgressModel saved = progressRepository.save(progress);

        // Map to output DTO
        ProgressDTO dto = new ProgressDTO();
        dto.setId(saved.getId());
        dto.setStage(saved.getStage());
        dto.setStartDate(saved.getStartDate());
        dto.setExpectedDate(saved.getExpectedDate());
        dto.setProgressPercentage(saved.getProgressPercentage());
        dto.setPaidAmount(saved.getPaidAmount());
        dto.setRemainingAmount(saved.getRemainingAmount());
        dto.setCustomQuoteId(saved.getCustomQuote().getId());

        return ResponseEntity.ok(dto);
    }


}