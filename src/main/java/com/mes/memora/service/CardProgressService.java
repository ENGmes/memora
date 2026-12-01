package com.mes.memora.service;

import org.springframework.stereotype.Service;

import com.mes.memora.model.CardProgress;
import com.mes.memora.repository.CardProgressRepository;

@Service
public class CardProgressService {

    private final CardProgressRepository cardProgressRepository;

    public CardProgressService(CardProgressRepository cardProgressRepository) {
        this.cardProgressRepository = cardProgressRepository;
    }

    public CardProgress saveProgress(CardProgress progress) {
        return cardProgressRepository.save(progress);
    }

    public CardProgress getProgressById(int id) {
        return cardProgressRepository.findById(id).orElse(null);
    }

    public void deleteProgress(int id) {
        cardProgressRepository.deleteById(id);
    }
}