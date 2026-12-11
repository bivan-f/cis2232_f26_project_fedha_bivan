package ca.hccis.files.repository;

import ca.hccis.files.entity.PokemonCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PokemonCardRepository
        extends JpaRepository<PokemonCard, Integer> {

    List<PokemonCard> findByCardTypeContainingIgnoreCase(
            String cardType);
}