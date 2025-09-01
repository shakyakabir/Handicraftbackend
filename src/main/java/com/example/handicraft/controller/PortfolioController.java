package com.example.handicraft.controller;

import com.example.handicraft.model.Material;
import com.example.handicraft.model.Portfolio;
import com.example.handicraft.repository.MaterialRepository;
import com.example.handicraft.repository.PortfolioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class PortfolioController {

    @Autowired
    private PortfolioRepository portfolioRepository;

    @Autowired
    private MaterialRepository materialRepository;

//    @PostMapping("/portfolio")
//    public ResponseEntity<String>addPorfolio(@RequestBody Portfolio portfolio) {
//
////            String base64 = portfolio.getImage();
////            if (base64.contains(",")) {
////                base64= base64.split(",")[1]; // remove "data:image/png;base64,"
////            }
//        try {
//            String base64 = portfolio.getImage();
//            if (base64.contains(",")) {
//                base64 = base64.split(",")[1]; // remove prefix if present
//            }
//            byte[] imageBytes = Base64.getDecoder().decode(base64);
//
//            String uploadDir = "uploads/";
//            File directory = new File(uploadDir);
//            if (!directory.exists()) {
//                directory.mkdirs();
//            }
//
//            String pathfile = uploadDir + System.currentTimeMillis() + ".png";
//            Files.write(Paths.get(pathfile), imageBytes);
//
//
//            Material material = materialRepository.findById(portfolio.getCategory().getId())
//                    .orElseThrow(() -> new RuntimeException("Material not found"));
//            Portfolio portfolio1 = new Portfolio();
//            portfolio1.setTitle(portfolio.getTitle());
//            portfolio1.setDescription(portfolio.getDescription());
//            portfolio1.setLocation(portfolio.getLocation());
//            portfolio1.setSize(portfolio.getSize());
//            portfolio1.setImage(pathfile);
//            portfolio1.setCategory(material);
//            portfolio1.setPrice(portfolio.getPrice());
//
//            portfolioRepository.save(portfolio1);
//            return ResponseEntity.ok("Product saved successfully!");
//        } catch (Exception e) {
//            return ResponseEntity.status(500).body("Error: " + e.getMessage());
//        }
//    }

    @PostMapping(value = "/portfolio", consumes = "multipart/form-data")
    public ResponseEntity<String> addPortfolio(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("price") double price,
            @RequestParam("location") String location,
            @RequestParam("size") int size,
            @RequestParam("categoryId") Long categoryId,
            @RequestParam("file") MultipartFile file
    ) {
        try {
            String uploadDir = System.getProperty("user.dir") + File.separator + "uploads" + File.separator;
            File directory = new File(uploadDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

//            String pathfile = uploadDir + System.currentTimeMillis() + "_" + file.getOriginalFilename();
//            file.transferTo(new File(pathfile));
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            file.transferTo(new File(uploadDir + fileName));

            Material material = materialRepository.findById(categoryId)
                    .orElseThrow(() -> new RuntimeException("Material not found"));

            Portfolio portfolio1 = new Portfolio();
            portfolio1.setTitle(title);
            portfolio1.setDescription(description);
            portfolio1.setLocation(location);
            portfolio1.setSize(size);
            portfolio1.setImage(fileName);
            portfolio1.setCategory(material);
            portfolio1.setPrice(price);

            portfolioRepository.save(portfolio1);
            return ResponseEntity.ok("Product saved successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
    @GetMapping("/portfolio")
    public ResponseEntity<List<Portfolio>> getAllPortfolios() {
        List<Portfolio> portfolios = portfolioRepository.findAll();

        // Convert stored filename into full URL
        portfolios.forEach(p -> {
            String imageUrl = "http://localhost:8080/uploads/" + p.getImage();
            p.setImage(imageUrl);
        });

        return ResponseEntity.ok(portfolios);
    }
}
