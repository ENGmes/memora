
package com.mes.memora.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mes.memora.model.Deck;
import com.mes.memora.model.User;
import com.mes.memora.service.CardService;
import com.mes.memora.service.DeckService;

@Controller
public class PracticeController {

    private final DeckService deckService;
    private final CardService cardService;

    public PracticeController(DeckService deckService,
                              CardService cardService) {
        this.deckService = deckService;
        this.cardService = cardService;
    }

    @GetMapping("/practice/choose/{deckId}")
    public String choosePractice(@PathVariable int deckId,
                                 @AuthenticationPrincipal User user,
                                 Model model) {

        Deck deck = deckService.getDeckById(deckId);

        if (deck == null || deck.getUser().getId() != user.getId()) {
            return "redirect:/decks";
        }

        model.addAttribute("deck", deck);
        model.addAttribute("initial",
                user.getUsername().substring(0, 1).toUpperCase());

        return "choosePractice";
    }

    @GetMapping("/practice/flashcards/{deckId}")
    public String flashcards(@PathVariable int deckId,
                             @AuthenticationPrincipal User user,
                             Model model) {

        Deck deck = deckService.getDeckById(deckId);

        if (deck == null || deck.getUser().getId() != user.getId()) {
            return "redirect:/decks";
        }

        model.addAttribute("deck", deck);
        model.addAttribute("cards", cardService.getCardsByDeckId(deckId));

        return "flashcards";
    }

    @GetMapping("/practice/multiple-choice/{deckId}")
    public String multipleChoice(@PathVariable int deckId,
                                 @AuthenticationPrincipal User user,
                                 Model model) {

        Deck deck = deckService.getDeckById(deckId);

        if (deck == null || deck.getUser().getId() != user.getId()) {
            return "redirect:/decks";
        }

        model.addAttribute("deck", deck);
        model.addAttribute("cards", cardService.getCardsByDeckId(deckId));

        return "multipleChoice";
    }

    @GetMapping("/practice/match/{deckId}")
    public String match(@PathVariable int deckId,
                        @AuthenticationPrincipal User user,
                        Model model) {

        Deck deck = deckService.getDeckById(deckId);

        if (deck == null || deck.getUser().getId() != user.getId()) {
            return "redirect:/decks";
        }

        model.addAttribute("deck", deck);
        model.addAttribute("cards", cardService.getCardsByDeckId(deckId));

        return "match";
    }

    @GetMapping("/practice/writing/{deckId}")
    public String writing(@PathVariable int deckId,
                          @AuthenticationPrincipal User user,
                          Model model) {

        Deck deck = deckService.getDeckById(deckId);

        if (deck == null || deck.getUser().getId() != user.getId()) {
            return "redirect:/decks";
        }

        model.addAttribute("deck", deck);
        model.addAttribute("cards", cardService.getCardsByDeckId(deckId));

        return "writing";
    }
}
