package com.mes.memora.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mes.memora.model.CardProgress;

public interface CardProgressRepository extends JpaRepository<CardProgress, Integer> {

    void deleteByCard_Deck_Id(int deckId);

}
