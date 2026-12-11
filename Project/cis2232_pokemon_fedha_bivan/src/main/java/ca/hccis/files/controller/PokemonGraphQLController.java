package ca.hccis.files.controller;

import ca.hccis.files.entity.PokemonCard;
import ca.hccis.files.repository.PokemonCardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class PokemonGraphQLController {

    @Autowired
    private PokemonCardRepository repository;

    @QueryMapping
    public List<PokemonCard> allPokemon() {
        return repository.findAll();
    }
}