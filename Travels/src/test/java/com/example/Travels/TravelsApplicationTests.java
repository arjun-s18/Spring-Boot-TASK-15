package com.example.Travels;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.Travels.modal.Travel;
import com.example.Travels.repository.TravelRepository;

@SpringBootTest
public class TravelsApplicationTests {

    @Autowired
    private TravelRepository travelRepository;

    @Test
    void testCreateTravel() {
        Travel travel = new Travel("TestName", "TestDeparture", "TestDestiny", 100, "10:00", "12:00");
        Travel saved = travelRepository.save(travel);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("TestName");
        assertThat(saved.getDeparture()).isEqualTo("TestDeparture");
        assertThat(saved.getDestiny()).isEqualTo("TestDestiny");
        assertThat(saved.getPrice()).isEqualTo(100);
        assertThat(saved.getDepTime()).isEqualTo("10:00");
        assertThat(saved.getDesTime()).isEqualTo("12:00");
    }

    @Test
    void testFindTravelById() {
        Travel travel = new Travel("FindName", "FindDeparture", "FindDestiny", 200, "11:00", "13:00");
        Travel saved = travelRepository.save(travel);
        Travel found = travelRepository.findById(saved.getId()).orElse(null);
        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("FindName");
    }

    @Test
    void testUpdateTravel() {
        Travel travel = new Travel("UpdateName", "UpdateDeparture", "UpdateDestiny", 300, "12:00", "14:00");
        Travel saved = travelRepository.save(travel);
        saved.setName("UpdatedName");
        Travel updated = travelRepository.save(saved);
        assertThat(updated.getName()).isEqualTo("UpdatedName");
    }

    @Test
    void testDeleteTravel() {
        Travel travel = new Travel("DeleteName", "DeleteDeparture", "DeleteDestiny", 400, "13:00", "15:00");
        Travel saved = travelRepository.save(travel);
        Long id = saved.getId();
        travelRepository.deleteById(id);
        Travel deleted = travelRepository.findById(id).orElse(null);
        assertThat(deleted).isNull();
    }

    @Test
    void testFindByPrice() {
        Travel travel = new Travel("PriceName", "PriceDeparture", "PriceDestiny", 500, "14:00", "16:00");
        travelRepository.save(travel);
        assertThat(travelRepository.findByPrice(500)).extracting("name").contains("PriceName");
    }

    @Test
    void testFindByDepartureContaining() {
        Travel travel = new Travel("DepartName", "SpecialDeparture", "DepartDestiny", 600, "15:00", "17:00");
        travelRepository.save(travel);
        assertThat(travelRepository.findByDepartureContaining("Special")).extracting("departure").contains("SpecialDeparture");
    }
}