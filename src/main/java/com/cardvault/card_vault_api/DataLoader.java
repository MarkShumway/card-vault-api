package com.cardvault.card_vault_api;

import com.cardvault.card_vault_api.model.Card;
import com.cardvault.card_vault_api.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final CardRepository cardRepository;

    @Override
    public void run(String... args) throws Exception {
        if (cardRepository.count() == 0) {
            cardRepository.saveAll(List.of(
                    Card.builder()
                            .playerName("Mark Shumway")
                            .year(1990)
                            .brand("Bowman")
                            .set("Update Series")
                            .cardNumber("US175")
                            .sport("Baseball")
                            .team("Los Angeles Dodgers")
                            .condition(Card.Condition.GRADED)
                            .grade("9")
                            .grader("PSA")
                            .estimatedValue(new BigDecimal("10.00"))
                            .notes("Rookie card")
                            .build(),
                    Card.builder()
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
                            .build(),
                    Card.builder()
                            .playerName("Patrick Mahomes")
                            .year(2017)
                            .brand("Panini")
                            .set("Prizm")
                            .cardNumber("#269")
                            .sport("Football")
                            .team("Kansas City Chiefs")
                            .condition(Card.Condition.GRADED)
                            .grade("10")
                            .grader("BGS")
                            .estimatedValue(new BigDecimal("800.00"))
                            .notes("Rookie Prizm")
                            .build(),
                    Card.builder()
                            .playerName("Luka Doncic")
                            .year(2018)
                            .brand("Panini")
                            .set("Prizm")
                            .cardNumber("#280")
                            .sport("Basketball")
                            .team("Dallas Mavericks")
                            .condition(Card.Condition.GRADED)
                            .grade("9.5")
                            .grader("BGS")
                            .estimatedValue(new BigDecimal("600.00"))
                            .notes("Rookie card")
                            .build(),
                    Card.builder()
                            .playerName("Nolan Ryan")
                            .year(1975)
                            .brand("Topps")
                            .set("Base")
                            .cardNumber("#500")
                            .sport("Baseball")
                            .team("California Angels")
                            .condition(Card.Condition.RAW)
                            .estimatedValue(new BigDecimal("85.00"))
                            .notes("Great condition for age")
                            .build(),
                    Card.builder()
                            .playerName("Connor McDavid")
                            .year(2015)
                            .brand("Upper Deck")
                            .set("Young Guns")
                            .cardNumber("#201")
                            .sport("Hockey")
                            .team("Edmonton Oilers")
                            .condition(Card.Condition.GRADED)
                            .grade("10")
                            .grader("PSA")
                            .estimatedValue(new BigDecimal("1200.00"))
                            .notes("Young Guns rookie")
                            .build()
            ));
            System.out.println("Seed data loaded successfully.");
        }
    }
}
