package com.example.handicraft.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class ProgressModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stage;
    private LocalDate startDate;
    private LocalDate expectedDate;
    private Integer progressPercentage;
    private Double paidAmount;
    private Double remainingAmount;
    @ManyToOne
    @JoinColumn(name = "custom_quote_id")
    private CustomQuote customQuote;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStage() {
        return stage;
    }

    public void setStage(String stage) {
        this.stage = stage;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getExpectedDate() {
        return expectedDate;
    }

    public void setExpectedDate(LocalDate expectedDate) {
        this.expectedDate = expectedDate;
    }

    public Integer getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(Integer progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public Double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(Double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public Double getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(Double remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public CustomQuote getCustomQuote() {
        return customQuote;
    }

    public void setCustomQuote(CustomQuote customQuote) {
        this.customQuote = customQuote;
    }
}
