package com.cardvault.card_vault_api.controller;

import com.cardvault.card_vault_api.model.Card;
import com.cardvault.card_vault_api.service.CardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @GetMapping
    public ResponseEntity<List<Card>> getAllCards() {
        return ResponseEntity.ok(cardService.getAllCards());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Card> getCardById(@PathVariable Long id) {
        return ResponseEntity.ok(cardService.getCardById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Card>> searchCards(
            @RequestParam(required = false) String playerName,
            @RequestParam(required = false) String sport,
            @RequestParam(required = false) String team,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String grader,
            @RequestParam(required = false) Card.Condition condition) {

        if (playerName != null) return ResponseEntity.ok(cardService.searchByPlayerName(playerName));
        if (sport != null)      return ResponseEntity.ok(cardService.getCardsBySport(sport));
        if (team != null)       return ResponseEntity.ok(cardService.getCardsByTeam(team));
        if (year != null)       return ResponseEntity.ok(cardService.getCardsByYear(year));
        if (brand != null)      return ResponseEntity.ok(cardService.getCardsByBrand(brand));
        if (grader != null)     return ResponseEntity.ok(cardService.getCardsByGrader(grader));
        if (condition != null)  return ResponseEntity.ok(cardService.getCardsByCondition(condition));

        return ResponseEntity.ok(cardService.getAllCards());
    }

    @PostMapping
    public ResponseEntity<Card> createCard(@Valid @RequestBody Card card) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cardService.createCard(card));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Card> updateCard(
            @PathVariable Long id,
            @Valid @RequestBody Card card) {
        return ResponseEntity.ok(cardService.updateCard(id, card));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCard(@PathVariable Long id) {
        cardService.deleteCard(id);
        return ResponseEntity.noContent().build();
    }
}
