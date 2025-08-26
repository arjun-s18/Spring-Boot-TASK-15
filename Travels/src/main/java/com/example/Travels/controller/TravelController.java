package com.example.Travels.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Travels.modal.Travel;
import com.example.Travels.repository.TravelRepository;

@RestController
@RequestMapping("/api")
public class TravelController {

    @Autowired
    TravelRepository travelRepository;

    @GetMapping("/travels")
    public ResponseEntity<List<Travel>> getAllTravels() {
        try {
            List<Travel> travels = new ArrayList<>();
            travelRepository.findAll().forEach(travels::add);

            if (travels.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(travels, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/travels/{id}")
    public ResponseEntity<Travel> getTravelById(@PathVariable("id") long id) {
        Optional<Travel> travelData = travelRepository.findById(id);

        return travelData.map(travel -> new ResponseEntity<>(travel, HttpStatus.OK))
                         .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/travels")
    public ResponseEntity<Travel> createTravel(@RequestBody Travel travel) {
        try {
            Travel s1 = new Travel(
                travel.getName(),
                travel.getDeparture(),
                travel.getDestiny(),
                travel.getPrice(),
                travel.getDepTime(),
                travel.getDesTime()
            );

            Travel _travel = travelRepository.save(s1);
            return new ResponseEntity<>(_travel, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/travels/{id}")
    public ResponseEntity<Travel> updateTravel(@PathVariable("id") long id, @RequestBody Travel travel) {
        Optional<Travel> travelData = travelRepository.findById(id);

        if (travelData.isPresent()) {
            Travel _travel = travelData.get();
            _travel.setName(travel.getName());
            _travel.setDeparture(travel.getDeparture());
            _travel.setDestiny(travel.getDestiny());
            _travel.setPrice(travel.getPrice());
            _travel.setDepTime(travel.getDepTime());
            _travel.setDesTime(travel.getDesTime());

            return new ResponseEntity<>(travelRepository.save(_travel), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/travels/{id}")
    public ResponseEntity<HttpStatus> deleteTravel(@PathVariable("id") long id) {
        try {
            travelRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/travels")
    public ResponseEntity<HttpStatus> deleteAllTravels() {
        try {
            travelRepository.deleteAll();
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/travels/price")
    public ResponseEntity<List<Travel>> findByPrice() {
        try {
            List<Travel> travel = travelRepository.findByPrice(50);

            if (travel.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(travel, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/travels/departure")
    public ResponseEntity<List<Travel>> getAllTravelsByDeparture(@RequestParam(required = true) String departure) {
        try {
            List<Travel> travels = new ArrayList<>();
            travelRepository.findByDepartureContaining(departure).forEach(travels::add);

            if (travels.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(travels, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/travels/dep-time/{depTime}")
    public ResponseEntity<List<Travel>> getAllTravelsByDepTime(@PathVariable("depTime") int depTime) {
        try {
            List<Travel> travels = new ArrayList<>();
                // travelRepository.findByDepTime(depTime).forEach(travels::add);

            if (travels.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(travels, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/travels/destiny")
    public ResponseEntity<List<Travel>> getAllTravelsByDestiny(@RequestParam(required = true) String destiny) {
        try {
            List<Travel> travels = new ArrayList<>();
                // travelRepository.findByDestinyContaining(destiny).forEach(travels::add);

            if (travels.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(travels, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}