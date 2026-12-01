package com.mes.memora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mes.memora.model.Card;

public interface CardRepository extends JpaRepository<Card, Integer> {

    List<Card> findByDeck_Id(int deckId);
    void deleteByDeck_Id(int deckId);

}