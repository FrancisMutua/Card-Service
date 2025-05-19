package com.bank.card.controller;

import com.bank.card.entity.Card;
import com.bank.card.repo.CardRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    @Autowired
    private CardRepository cardRepository;

    @GetMapping
    public Page<Map<String, Object>> getCards(
            @RequestParam(required = false) String alias,
            @RequestParam(required = false) Card.CardType type,
            @RequestParam(required = false) String pan,
            @RequestParam(defaultValue = "false") boolean unmask,
            Pageable pageable) {

        Page<Card> cards = cardRepository.findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (alias != null) predicates.add(cb.like(cb.lower(root.get("cardAlias")), "%" + alias.toLowerCase() + "%"));
            if (type != null) predicates.add(cb.equal(root.get("type"), type));
            if (pan != null) predicates.add(cb.like(root.get("pan"), "%" + pan + "%"));
            return cb.and(predicates.toArray(new Predicate[0]));
        }, pageable);

        return cards.map(card -> Map.of(
                "cardId", card.getCardId(),
                "cardAlias", card.getCardAlias(),
                "type", card.getType(),
                "pan", card.getMaskedPan(unmask),
                "cvv", card.getMaskedCvv(unmask)
        ));
    }

    @PostMapping
    public Card createCard(@RequestBody Card card) {
        long count = cardRepository.countByCardType(card.getType());
        if (count >= 1) throw new IllegalArgumentException("Only one card of each type allowed per account");
        card.setCardId(UUID.randomUUID().toString());
        return cardRepository.save(card);
    }

    @PutMapping("/{id}")
    public Card updateCardAlias(@PathVariable String id, @RequestBody Map<String, String> body) {
        Card card = cardRepository.findById(id).orElseThrow();
        card.setCardAlias(body.get("cardAlias"));
        return cardRepository.save(card);
    }

    @DeleteMapping("/{id}")
    public void deleteCard(@PathVariable String id) {
        cardRepository.deleteById(id);
    }
}

