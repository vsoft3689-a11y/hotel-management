package com.hotel.hotel.service;

import com.hotel.hotel.entity.Hotel;
import com.hotel.hotel.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelService {

    private final HotelRepository repo;

    public HotelService(HotelRepository repo) {
        this.repo = repo;
    }

    public Hotel addHotel(Hotel hotel) {
        return repo.save(hotel);
    }

    public Hotel updateHotel(Hotel hotel) {
        return repo.save(hotel);
    }

    public void deleteHotel(Long id) {
        repo.deleteById(id);
    }

    public Optional<Hotel> getHotelById(Long id) {
        return repo.findById(id);
    }

    public List<Hotel> getAllHotels() {
        return repo.findAll();
    }

    public List<Hotel> getHotelsByArea(String area) {
        return repo.findByAreaContainingIgnoreCase(area);
    }

    public List<Hotel> getHotelsByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }
}
