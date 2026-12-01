
package com.mes.memora.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.mes.memora.model.Card;
import com.mes.memora.model.Deck;
import com.mes.memora.model.User;
import com.mes.memora.service.CardService;
import com.mes.memora.service.DeckService;

@Controller
public class CardController {

    private final CardService cardService;
    private final DeckService deckService;

    public CardController(CardService cardService,
                          DeckService deckService) {
        this.cardService = cardService;
        this.deckService = deckService;
    }

    @GetMapping("/decks/{deckId}/cards/create")
    public String createCard(@PathVariable int deckId,
                             @AuthenticationPrincipal User user,
                             Model model) {

        Deck deck = deckService.getDeckById(deckId);

        if (deck == null || deck.getUser().getId() != user.getId()) {
            return "redirect:/decks";
        }

        model.addAttribute("deckId", deckId);

        return "createCard";
    }

    @PostMapping("/decks/{deckId}/cards/create")
    public String saveCard(@PathVariable int deckId,
                           @ModelAttribute Card card,
                           @AuthenticationPrincipal User user) {

        Deck deck = deckService.getDeckById(deckId);

        if (deck == null || deck.getUser().getId() != user.getId()) {
            return "redirect:/decks";
        }

        card.setDeck(deck);

        cardService.saveCard(card);

        return "redirect:/decks/" + deckId;
    }

    @PostMapping("/decks/{deckId}/cards/{cardId}/delete")
    public String deleteCard(@PathVariable int deckId,
                             @PathVariable int cardId,
                             @AuthenticationPrincipal User user) {

        Deck deck = deckService.getDeckById(deckId);
        Card card = cardService.getCardById(cardId);

        if (deck == null || deck.getUser().getId() != user.getId()) {
            return "redirect:/decks";
        }

        if (card == null || card.getDeck().getId() != deckId) {
            return "redirect:/decks/" + deckId;
        }

        cardService.deleteCard(cardId);

        return "redirect:/decks/" + deckId;
    }
}
