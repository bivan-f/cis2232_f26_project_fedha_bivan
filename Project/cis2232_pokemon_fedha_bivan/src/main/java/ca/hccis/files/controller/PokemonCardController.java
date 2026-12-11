package ca.hccis.files.controller;

import ca.hccis.files.dao.ReportDAO;
import ca.hccis.files.entity.PokemonCard;
import ca.hccis.files.repository.PokemonCardRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Controls Pokémon Card functionality.
 *
 * Handles CRUD operations, reports,
 * searching and business validation.
 *
 * @author Bivan Fedha
 * @since 2026
 */

@Controller
@RequestMapping("/pokemon")
public class PokemonCardController {

    @Autowired
    private PokemonCardRepository repository;

    @GetMapping("")
    public String listCards(Model model) {

        model.addAttribute(
                "cards",
                repository.findAll());

        return "pokemon/list";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam String type,
            Model model) {

        model.addAttribute(
                "cards",
                repository.findByCardTypeContainingIgnoreCase(
                        type));

        return "pokemon/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {

        model.addAttribute(
                "pokemonCard",
                new PokemonCard());

        return "pokemon/add";
    }

    @PostMapping("/add")
    public String addCard(
            @Valid PokemonCard pokemonCard,
            BindingResult result) {

        if (result.hasErrors()) {
            return "pokemon/add";
        }
        if (pokemonCard.getCardHitPoints() > 1000) {

            result.rejectValue(
                    "cardHitPoints",
                    "",
                    "HP cannot be greater than 1000");

            return "pokemon/add";
        }

        repository.save(pokemonCard);

        return "redirect:/pokemon";
    }

    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable Integer id,
            Model model) {

        model.addAttribute(
                "pokemonCard",
                repository.findById(id).orElse(null));

        return "pokemon/edit";

    }

    @PostMapping("/update")
    public String update(
            @Valid PokemonCard pokemonCard,
            BindingResult result) {

        if (pokemonCard.getCardHitPoints() > 1000) {

            result.rejectValue(
                    "cardHitPoints",
                    "",
                    "HP cannot be greater than 1000");

            return "pokemon/edit";
        }

        repository.save(pokemonCard);

        return "redirect:/pokemon";
    }

    @GetMapping("/delete/{id}")
    public String delete(
            @PathVariable Integer id) {

        repository.deleteById(id);

        return "redirect:/pokemon";
    }

    @GetMapping("/report")
    public String showReport() {

        return "pokemon/report";
    }

    @PostMapping("/report")
    public String runReport(
            @RequestParam String cardType,
            Model model) {

        ReportDAO dao =
                new ReportDAO();

        List<PokemonCard> cards =
                dao.getCardsByType(cardType);

        model.addAttribute("cards", cards);

        saveReport(cards, cardType);

        return "pokemon/report";
    }

    private void saveReport(
            List<PokemonCard> cards,
            String cardType) {

        try {

            File folder =
                    new File("C:\\cis2232");

            folder.mkdirs();

            String fileName =
                    "C:\\cis2232\\PokemonTypeReport_"
                            + cardType + "_"
                            + LocalDateTime.now()
                            .toString()
                            .replace(":", "")
                            .replace("-", "")
                            + ".txt";

            FileWriter writer =
                    new FileWriter(fileName);

            writer.write(
                    "Pokemon Type Report\n\n");

            for (PokemonCard card : cards) {

                writer.write(
                        card.getId()
                                + " "
                                + card.getCardName()
                                + " "
                                + card.getCardType()
                                + "\n");
            }

            writer.close();

        } catch (Exception ex) {

            ex.printStackTrace();
        }
    }
}