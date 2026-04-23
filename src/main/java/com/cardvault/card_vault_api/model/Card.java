package com.cardvault.card_vault_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cards")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Player name is required")
    @Column(nullable = false)
    private String playerName;

    @NotNull(message = "Year is required")
    @Column(name = "card_year", nullable = false)
    private Integer year;

    @NotBlank(message = "Brand is required")
    @Column(nullable = false)
    private String brand;      // Topps, Bowman, Donruss, etc.

    @Column(name = "card_set")
    private String set;        // e.g. "Chrome", "Heritage"
    private String cardNumber; // e.g. "#154"
    private String sport;      // Baseball, Football, Basketball
    private String team;

    @Enumerated(EnumType.STRING)
    private Condition condition;

    private String grade;      // e.g. "9.5", "10"
    private String grader;     // PSA, BGS, SGC

    @Positive(message = "Estimated value must be positive")
    @Column(precision = 10, scale = 2)
    private BigDecimal estimatedValue;

    @Column(length = 1000)
    private String notes;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum Condition {
        RAW, GRADED
    }
}
