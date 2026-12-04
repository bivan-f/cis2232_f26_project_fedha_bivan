package ca.hccis.files.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "pokemon_cards")
public class PokemonCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    private String cardName;

    @NotBlank
    private String cardType;

    @Positive
    private int cardHitPoints;

    private String cardAttackName;

    private int cardAttackDamage;

    public PokemonCard() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public int getCardHitPoints() {
        return cardHitPoints;
    }

    public void setCardHitPoints(int cardHitPoints) {
        this.cardHitPoints = cardHitPoints;
    }

    public String getCardAttackName() {
        return cardAttackName;
    }

    public void setCardAttackName(String cardAttackName) {
        this.cardAttackName = cardAttackName;
    }

    public int getCardAttackDamage() {
        return cardAttackDamage;
    }

    public void setCardAttackDamage(int cardAttackDamage) {
        this.cardAttackDamage = cardAttackDamage;
    }
}