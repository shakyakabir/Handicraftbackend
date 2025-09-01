package com.example.handicraft.controller;

import com.example.handicraft.model.*;
import com.example.handicraft.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin(origins="http://localhost:5173")
public class contactController {
    @Autowired
    private ContactRepository consulationRepo;

    @PostMapping("/consulation")
    public String Consulation(@RequestBody Consulation consulation){

        consulationRepo.save(consulation);
        return("success");
    }
    @Autowired
private MaterialRepository materialRepository;
    @GetMapping("/materials")
    public List<Material> getAllMaterial(){
    return materialRepository.findAll();
    }
    @PostMapping("/materials")
    public String Material(@RequestBody Material material){
        materialRepository.save(material);
        return ("success");
    }
    @Autowired
    private CustomQuoteRepository customQuoteRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/custom-quote")

//    public String createCustomQuote(@RequestBody CustomQuote customQuote) {
//        if(customQuote.getPreferedMaterial() != null && customQuote.getPreferedMaterial().getId() != null) {
//            Material material = materialRepository
//                    .findById(customQuote.getPreferedMaterial().getId())
//                    .orElseThrow(() -> new RuntimeException("Material not found"));
//            customQuote.setPreferedMaterial(material);
//
//        } else {
//            customQuote.setPreferedMaterial(null); // or throw error
//        }
//        customQuote.setId(null); // ensure new entity
//        customQuoteRepository.save(customQuote);
//        return "success";
//    }
    public ResponseEntity<CustomQuote> createCustomQuote(@RequestBody CustomQuote customQuote) {
        if (customQuote.getPreferedMaterial() != null && customQuote.getPreferedMaterial().getId() != null) {
            Material material = materialRepository
                    .findById(customQuote.getPreferedMaterial().getId())
                    .orElseThrow(() -> new RuntimeException("Material not found"));

            customQuote.setPreferedMaterial(material);
        } else {
            customQuote.setPreferedMaterial(null); // or throw error
        }
        if (customQuote.getUser() != null && customQuote.getUser().getId() != null) {
            User user = userRepository.findById(customQuote.getUser().getId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            customQuote.setUser(user);
        } else {
            throw new RuntimeException("User ID must be provided");
        }


        customQuote.setId(null); // ensure new entity
        customQuote.setStatus("Pending");

        CustomQuote savedQuote = customQuoteRepository.save(customQuote);
        return ResponseEntity.ok(savedQuote);
    }


    @GetMapping("CusterOrder")
    public ResponseEntity<List<CustomQuote>>getAllCustomerOrder(){
        List<CustomQuote> order= customQuoteRepository.findAll();
        return ResponseEntity.ok(order);
    }


//    @PatchMapping("/custom-quote/{id}")
//    public ResponseEntity<CustomQuote> updateCustomQuote(
//            @PathVariable Long id,
//            @RequestBody CustomQuote updatedQuote
//    ) {
//        CustomQuote existingQuote = customQuoteRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Quote not found"));
//
//        // Update fields if provided
//        if (updatedQuote.getSubject() != null)
//            existingQuote.setSubject(updatedQuote.getSubject());
//
//        if (updatedQuote.getSize() != null)
//            existingQuote.setSize(updatedQuote.getSize());
//
//        if (updatedQuote.getBudget() != null)
//            existingQuote.setBudget(updatedQuote.getBudget());
//
//        if (updatedQuote.getMessage() != null)
//            existingQuote.setMessage(updatedQuote.getMessage());
//
//        // Material
//        if (updatedQuote.getPreferedMaterial() != null &&
//                updatedQuote.getPreferedMaterial().getId() != null) {
//            Material material = materialRepository.findById(updatedQuote.getPreferedMaterial().getId())
//                    .orElseThrow(() -> new RuntimeException("Material not found"));
//            existingQuote.setPreferedMaterial(material);
//        }
//
//        if (updatedQuote.getStatus() != null)
//            existingQuote.setStatus(updatedQuote.getStatus());
//
//        CustomQuote savedQuote = customQuoteRepository.save(existingQuote);
//        return ResponseEntity.ok(savedQuote);
//    }


//    @PatchMapping("/custom-quote/{id}")
//    public ResponseEntity<CustomQuote> updateCustomQuote(
//            @PathVariable Long id,
//            @RequestBody CustomQuote updatedQuote
//    ) {
//        CustomQuote existingQuote = customQuoteRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Quote not found"));
//
//        // Update fields if provided
//        if (updatedQuote.getSubject() != null)
//            existingQuote.setSubject(updatedQuote.getSubject());
//
//        if (updatedQuote.getSize() != null)
//            existingQuote.setSize(updatedQuote.getSize());
//
//        if (updatedQuote.getBudget() != null)
//            existingQuote.setBudget(updatedQuote.getBudget());
//
//        if (updatedQuote.getMessage() != null)
//            existingQuote.setMessage(updatedQuote.getMessage());
//
//        if (updatedQuote.getPreferedMaterial() != null &&
//                updatedQuote.getPreferedMaterial().getId() != null) {
//            Material material = materialRepository.findById(updatedQuote.getPreferedMaterial().getId())
//                    .orElseThrow(() -> new RuntimeException("Material not found"));
//            existingQuote.setPreferedMaterial(material);
//        }
//
//        boolean justAccepted = false;
//        if (updatedQuote.getStatus() != null) {
//            // Check if status changed from Pending → Accepted
//            if ("Accepted".equals(updatedQuote.getStatus()) &&
//                    !"Accepted".equals(existingQuote.getStatus())) {
//                justAccepted = true;
//            }
//            existingQuote.setStatus(updatedQuote.getStatus());
//        }
//
//        CustomQuote savedQuote = customQuoteRepository.save(existingQuote);
//
//        // If just accepted, create ProgressModel
//        if (justAccepted) {
//            List<ProgressModel> existingProgress = progressRepository.findByCustomQuoteId(savedQuote.getId());
//            if (existingProgress.isEmpty()) {
//                ProgressModel progress = new ProgressModel();
//                progress.setCustomQuote(savedQuote);
//                progress.setStage("Not started");
//                progress.setProgressPercentage(0);
//                progress.setPaidAmount(0.0);
//                progress.setRemainingAmount(savedQuote.getBudget() != null ? savedQuote.getBudget() : 0.0);
//                progressRepository.save(progress);
//            }
//        }
//
//        return ResponseEntity.ok(savedQuote);
//    }
@Autowired
private NotificationRepository notificationRepository;

    @PatchMapping("/custom-quote/{id}")
    public ResponseEntity<CustomQuote> updateCustomQuote(
            @PathVariable Long id,
            @RequestBody CustomQuote updatedQuote
    ) {
        CustomQuote existingQuote = customQuoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quote not found"));

        // Update fields if provided
        if (updatedQuote.getSubject() != null)
            existingQuote.setSubject(updatedQuote.getSubject());

        if (updatedQuote.getSize() != null)
            existingQuote.setSize(updatedQuote.getSize());

        if (updatedQuote.getBudget() != null)
            existingQuote.setBudget(updatedQuote.getBudget());

        if (updatedQuote.getMessage() != null)
            existingQuote.setMessage(updatedQuote.getMessage());

        if (updatedQuote.getPreferedMaterial() != null &&
                updatedQuote.getPreferedMaterial().getId() != null) {
            Material material = materialRepository.findById(updatedQuote.getPreferedMaterial().getId())
                    .orElseThrow(() -> new RuntimeException("Material not found"));
            existingQuote.setPreferedMaterial(material);
        }

        boolean justAccepted = false;
        boolean justSent = false;

        if (updatedQuote.getStatus() != null) {
            // Check if status changed from Pending → Accepted
            if ("Accepted".equals(updatedQuote.getStatus()) &&
                    !"Accepted".equals(existingQuote.getStatus())) {
                justAccepted = true;
            }

            // Check if status changed to Send
            if ("Sent".equals(updatedQuote.getStatus()) &&
                    !"Sent".equals(existingQuote.getStatus())) {
                justSent = true;
            }

            existingQuote.setStatus(updatedQuote.getStatus());
        }

        CustomQuote savedQuote = customQuoteRepository.save(existingQuote);

        // If just accepted, create ProgressModel
        if (justAccepted) {
            List<ProgressModel> existingProgress = progressRepository.findByCustomQuoteId(savedQuote.getId());
            if (existingProgress.isEmpty()) {
                ProgressModel progress = new ProgressModel();
                progress.setCustomQuote(savedQuote);
                progress.setStage("Not started");
                progress.setProgressPercentage(0);
                progress.setPaidAmount(0.0);
                progress.setRemainingAmount(savedQuote.getBudget() != null ? savedQuote.getBudget() : 0.0);
                progressRepository.save(progress);
            }
        }

        // If just sent, create a notification
        if (justSent) {
            NotifyingTable notification = new NotifyingTable();
            notification.setTitle("New Quote Sent");
            notification.setMessage("Your quote has been sent successfully!");
            notification.setCustomQuote(savedQuote);
            notification.setCreatedAt(LocalDateTime.now());
            notificationRepository.save(notification);
        }

        return ResponseEntity.ok(savedQuote);
    }


    @GetMapping("/custom-quotes/user/{userId}")
    public ResponseEntity<List<CustomQuote>> getQuotesByUser(@PathVariable Long userId) {
        List<CustomQuote> quotes = customQuoteRepository.findByUserId(userId);
        return ResponseEntity.ok(quotes);
    }

    @Autowired
    private ProgressRepository progressRepository;
    @PostMapping("/customQuote/{id}")
    public ResponseEntity<String> acceptQuote(@PathVariable Long id) {
        // Fetch the managed entity from DB
        CustomQuote quote = customQuoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quote not found"));

        // Update status
        quote.setStatus("Accepted");
        customQuoteRepository.save(quote); // save updated status first

        // Check if initial progress already exists to prevent duplicates
        List<ProgressModel> existingProgress = progressRepository.findByCustomQuoteId(quote.getId());
        if (existingProgress.isEmpty()) {
            ProgressModel progress = new ProgressModel();
            progress.setCustomQuote(quote); // must use managed entity
            progress.setStage("Not started");
            progress.setProgressPercentage(0);
            progress.setPaidAmount(0.0);
            progress.setRemainingAmount(quote.getBudget() != null ? quote.getBudget() : 0.0);

            progressRepository.save(progress); // save progress
        }

        return ResponseEntity.ok("Quote accepted and initial progress created");
    }

    @GetMapping("/custom-quote/{id}")
    public ResponseEntity<CustomQuote> getCustomQuoteById(@PathVariable Long id) {
        CustomQuote quote = customQuoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quote not found"));
        return ResponseEntity.ok(quote);
    }

}





