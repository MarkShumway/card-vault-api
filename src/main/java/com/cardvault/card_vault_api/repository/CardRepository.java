package com.cardvault.card_vault_api.repository;

import com.cardvault.card_vault_api.model.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {

    List<Card> findByPlayerNameContainingIgnoreCase(String playerName);

    List<Card> findBySport(String sport);

    List<Card> findByTeam(String team);

    List<Card> findByYear(Integer year);

    List<Card> findByBrand(String brand);

    List<Card> findByGrader(String grader);

    List<Card> findByCondition(Card.Condition condition);

}
