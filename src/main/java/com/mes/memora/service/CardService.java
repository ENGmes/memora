package com.mes.memora.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mes.memora.model.Card;
import com.mes.memora.repository.CardRepository;

@Service
public class CardService {

    private final CardRepository cardRepository;

    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public Card saveCard(Card card) {
        return cardRepository.save(card);
    }

    public Card getCardById(int id) {
        return cardRepository.findById(id).orElse(null);
    }

    public void deleteCard(int id) {
        cardRepository.deleteById(id);
    }

    public List<Card> getCardsByDeckId(int deckId) {
        return cardRepository.findByDeck_Id(deckId);
    }
}