
package com.mes.memora.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.mes.memora.model.Deck;
import com.mes.memora.model.User;
import com.mes.memora.service.CardService;
import com.mes.memora.service.DeckService;

@Controller
public class DeckController {

    private final DeckService deckService;
    private final CardService cardService;

    public DeckController(DeckService deckService,
                          CardService cardService) {
        this.deckService = deckService;
        this.cardService = cardService;
    }

    @GetMapping("/decks")
    public String decks(@AuthenticationPrincipal User user, Model model) {

        model.addAttribute("initial",
                user.getUsername().substring(0, 1).toUpperCase());

        model.addAttribute("decks",
                deckService.getDecksByUserId(user.getId()));

        return "decks";
    }

    @GetMapping("/decks/create")
    public String createDeck() {
        return "createDeck";
    }

    @PostMapping("/decks/create")
    public String saveDeck(@ModelAttribute Deck deck,@AuthenticationPrincipal User user) {

        deck.setUser(user);

        deckService.saveDeck(deck);

        return "redirect:/decks";
    }

    @GetMapping("/decks/{id}")
    public String deckDetails(@PathVariable int id,
                              @AuthenticationPrincipal User user,
                              Model model) {

        Deck deck = deckService.getDeckById(id);

        if (deck == null || deck.getUser().getId() != user.getId()) {
            return "redirect:/decks";
        }

        model.addAttribute("deck", deck);
        model.addAttribute("cards",
                cardService.getCardsByDeckId(id));

        return "deckDetails";
    }

    @PostMapping("/decks/{id}/delete")
    public String deleteDeck(@PathVariable int id,
                             @AuthenticationPrincipal User user) {

        Deck deck = deckService.getDeckById(id);

        if (deck == null || deck.getUser().getId() != user.getId()) {
            return "redirect:/decks";
        }

        deckService.deleteDeck(id);

        return "redirect:/decks";
    }
}
