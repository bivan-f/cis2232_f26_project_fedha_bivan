package ca.hccis.files;

import ca.hccis.files.entity.PokemonCard;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PokemonTests {

    @Test
    void hpIsPositive() {

        PokemonCard card =
                new PokemonCard();

        card.setCardHitPoints(100);

        assertTrue(
                card.getCardHitPoints() > 0);
    }

    @Test
    void damageIsPositive() {

        PokemonCard card =
                new PokemonCard();

        card.setCardAttackDamage(50);

        assertTrue(
                card.getCardAttackDamage() >= 0);
    }

    @Test
    void cardNameCanBeStored() {

        PokemonCard card =
                new PokemonCard();

        card.setCardName("Charizard");

        assertEquals(
                "Charizard",
                card.getCardName());
    }

    @Test
    void cardTypeCanBeStored() {

        PokemonCard card =
                new PokemonCard();

        card.setCardType("Fire");

        assertEquals(
                "Fire",
                card.getCardType());
    }
}