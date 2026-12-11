package ca.hccis.files.controller;

import ca.hccis.files.entity.PokemonCard;
import ca.hccis.files.repository.PokemonCardRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonApiController {

    @Autowired
    private PokemonCardRepository repository;

    @GetMapping
    public List<PokemonCard> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PokemonCard> getOne(
            @PathVariable Integer id) {

        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(
                        ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> addPokemon(
            @Valid @RequestBody PokemonCard pokemonCard) {

        PokemonCard saved =
                repository.save(pokemonCard);

        return new ResponseEntity<>(
                saved,
                HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePokemon(
            @PathVariable Integer id) {

        if (!repository.existsById(id)) {

            return ResponseEntity
                    .notFound()
                    .build();
        }

        repository.deleteById(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}