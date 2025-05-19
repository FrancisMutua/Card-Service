package com.bank.card.repo;

import com.bank.card.entity.Card;
import org.springframework.data.jpa.repository.*;

public interface CardRepository extends JpaRepository<Card, String>, JpaSpecificationExecutor<Card> {
    long countByCardType(Card.CardType type);
}
