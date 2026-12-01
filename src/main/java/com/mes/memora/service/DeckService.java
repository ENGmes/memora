package com.mes.memora.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mes.memora.model.Deck;
import com.mes.memora.repository.CardProgressRepository;
import com.mes.memora.repository.CardRepository;
import com.mes.memora.repository.DeckRepository;

import jakarta.transaction.Transactional;

@Service
public class DeckService {

    private final DeckRepository deckRepository;
    private final CardRepository cardRepository;
    private final CardProgressRepository cardProgressRepository;

    public DeckService(DeckRepository deckRepository,
                    CardRepository cardRepository,
                    CardProgressRepository cardProgressRepository) {
        this.deckRepository = deckRepository;
        this.cardRepository = cardRepository;
        this.cardProgressRepository = cardProgressRepository;
    }

    public Deck saveDeck(Deck deck) {
        return deckRepository.save(deck);
    }

    public Deck getDeckById(int id) {
        return deckRepository.findById(id).orElse(null);
    }

    public List<Deck> getDecksByUserId(int userId) {
        return deckRepository.findByUser_Id(userId);
    }

    @Transactional
    public void deleteDeck(int deckId) {

        cardProgressRepository.deleteByCard_Deck_Id(deckId);

        cardRepository.deleteByDeck_Id(deckId);

        deckRepository.deleteById(deckId);
    }
}