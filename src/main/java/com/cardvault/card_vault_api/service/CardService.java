package com.cardvault.card_vault_api.service;

import com.cardvault.card_vault_api.model.Card;
import com.cardvault.card_vault_api.repository.CardRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;

    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    public Card getCardById(Long id) {
        return cardRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Card not found with id: " + id));
    }

    public List<Card> searchByPlayerName(String playerName) {
        return cardRepository.findByPlayerNameContainingIgnoreCase(playerName);
    }

    public List<Card> getCardsBySport(String sport) {
        return cardRepository.findBySport(sport);
    }

    public List<Card> getCardsByTeam(String team) {
        return cardRepository.findByTeam(team);
    }

    public List<Card> getCardsByYear(Integer year) {
        return cardRepository.findByYear(year);
    }

    public List<Card> getCardsByBrand(String brand) {
        return cardRepository.findByBrand(brand);
    }

    public List<Card> getCardsByGrader(String grader) {
        return cardRepository.findByGrader(grader);
    }

    public List<Card> getCardsByCondition(Card.Condition condition) {
        return cardRepository.findByCondition(condition);
    }

    public Card createCard(Card card) {
        return cardRepository.save(card);
    }

    public Card updateCard(Long id, Card updatedCard) {
        Card existing = getCardById(id);

        existing.setPlayerName(updatedCard.getPlayerName());
        existing.setYear(updatedCard.getYear());
        existing.setBrand(updatedCard.getBrand());
        existing.setSet(updatedCard.getSet());
        existing.setCardNumber(updatedCard.getCardNumber());
        existing.setSport(updatedCard.getSport());
        existing.setTeam(updatedCard.getTeam());
        existing.setCondition(updatedCard.getCondition());
        existing.setGrade(updatedCard.getGrade());
        existing.setGrader(updatedCard.getGrader());
        existing.setEstimatedValue(updatedCard.getEstimatedValue());
        existing.setNotes(updatedCard.getNotes());

        return cardRepository.save(existing);
    }

    public void deleteCard(Long id) {
        getCardById(id); // throws if not found
        cardRepository.deleteById(id);
    }
}
