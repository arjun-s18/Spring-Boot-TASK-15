package com.example.Travels.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Travels.modal.Travel;

public interface TravelRepository extends JpaRepository<Travel, Long> {

    List<Travel> findByPrice(int price);
    List<Travel> findByDepartureContaining(String departure);
    // List<Travel> findByDepTime(int depTime);
    // List<Travel> findByDestinyContaining(String destiny);
}
