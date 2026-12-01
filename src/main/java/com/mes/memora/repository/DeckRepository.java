package com.mes.memora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mes.memora.model.Deck;

public interface DeckRepository extends JpaRepository<Deck, Integer> {

    List<Deck> findByUser_Id(int userId);

}










