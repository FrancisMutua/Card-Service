package com.bank.card.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cards")
public class Card {
    @Id
    private String cardId;

    @Column(nullable = false)
    private String cardAlias;

    @Enumerated(EnumType.STRING)
    private CardType type;

    @Column(nullable = false)
    private String pan;

    @Column(nullable = false)
    private String cvv;

    // Getters and Setters
    public String getMaskedPan(boolean showFull) {
        return showFull ? pan : "****-****-****-" + pan.substring(pan.length() - 4);
    }

    public String getMaskedCvv(boolean showFull) {
        return showFull ? cvv : "***";
    }

    public String getCardId() {
        return cardId;
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    public String getCardAlias() {
        return cardAlias;
    }

    public void setCardAlias(String cardAlias) {
        this.cardAlias = cardAlias;
    }

    public CardType getType() {
        return type;
    }

    public void setType(CardType type) {
        this.type = type;
    }

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public enum CardType {
        PHYSICAL, VIRTUAL
    }
}
