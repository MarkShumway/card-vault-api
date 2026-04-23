package com.cardvault.card_vault_api.service;

import com.cardvault.card_vault_api.model.Card;
import com.cardvault.card_vault_api.repository.CardRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CardServiceTest {

    @Mock
    private CardRepository cardRepository;

    @InjectMocks
    private CardService cardService;

    private Card testCard;

    @BeforeEach
    void setUp() {
        testCard = Card.builder()
                .id(1L)
                .playerName("Mike Trout")
                .year(2011)
                .brand("Topps")
                .set("Update Series")
                .cardNumber("US175")
                .sport("Baseball")
                .team("Los Angeles Angels")
                .condition(Card.Condition.GRADED)
                .grade("9")
                .grader("PSA")
                .estimatedValue(new BigDecimal("450.00"))
                .notes("Rookie card")
                .build();
    }

    @Test
    void getAllCards_returnsAllCards() {
        when(cardRepository.findAll()).thenReturn(List.of(testCard));

        List<Card> result = cardService.getAllCards();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getPlayerName()).isEqualTo("Mike Trout");
        verify(cardRepository, times(1)).findAll();
    }

    @Test
    void getCardById_returnsCard_whenFound() {
        when(cardRepository.findById(1L)).thenReturn(Optional.of(testCard));

        Card result = cardService.getCardById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getPlayerName()).isEqualTo("Mike Trout");
        assertThat(result.getYear()).isEqualTo(2011);
    }

    @Test
    void getCardById_throwsException_whenNotFound() {
        when(cardRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> cardService.getCardById(99L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void createCard_savesAndReturnsCard() {
        when(cardRepository.save(any(Card.class))).thenReturn(testCard);

        Card result = cardService.createCard(testCard);

        assertThat(result).isNotNull();
        assertThat(result.getPlayerName()).isEqualTo("Mike Trout");
        verify(cardRepository, times(1)).save(testCard);
    }

    @Test
    void updateCard_updatesAndReturnsCard() {
        Card updatedCard = Card.builder()
                .playerName("Mike Trout")
                .year(2011)
                .brand("Topps")
                .set("Update Series")
                .cardNumber("US175")
                .sport("Baseball")
                .team("Los Angeles Angels")
                .condition(Card.Condition.GRADED)
                .grade("9.5")
                .grader("PSA")
                .estimatedValue(new BigDecimal("550.00"))
                .notes("Upgraded estimate")
                .build();

        when(cardRepository.findById(1L)).thenReturn(Optional.of(testCard));
        when(cardRepository.save(any(Card.class))).thenReturn(testCard);

        Card result = cardService.updateCard(1L, updatedCard);

        assertThat(result).isNotNull();
        verify(cardRepository, times(1)).findById(1L);
        verify(cardRepository, times(1)).save(any(Card.class));
    }

    @Test
    void deleteCard_deletesCard_whenFound() {
        when(cardRepository.findById(1L)).thenReturn(Optional.of(testCard));

        cardService.deleteCard(1L);

        verify(cardRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteCard_throwsException_whenNotFound() {
        when(cardRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> cardService.deleteCard(99L))
                .isInstanceOf(EntityNotFoundException.class);

        verify(cardRepository, never()).deleteById(any());
    }

    @Test
    void searchByPlayerName_returnsMatchingCards() {
        when(cardRepository.findByPlayerNameContainingIgnoreCase("Trout"))
                .thenReturn(List.of(testCard));

        List<Card> result = cardService.searchByPlayerName("Trout");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getPlayerName()).isEqualTo("Mike Trout");
    }
}
