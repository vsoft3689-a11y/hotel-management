package com.hotel.hotel.service;

import com.hotel.hotel.entity.Room;
import com.hotel.hotel.entity.Hotel;
import com.hotel.hotel.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    private final RoomRepository repo;

    public RoomService(RoomRepository repo) {
        this.repo = repo;
    }

    public Room addRoom(Room room) {
        return repo.save(room);
    }

    public Room updateRoom(Room room) {
        return repo.save(room);
    }

    public void deleteRoom(Long id) {
        repo.deleteById(id);
    }

    public Optional<Room> getRoomById(Long id) {
        return repo.findById(id);
    }

    public List<Room> getRoomsByHotelAndStatus(Hotel hotel, String status) {
        return repo.findByHotelAndStatus(hotel, status);
    }

    public List<Room> getAllRooms() {
        return repo.findAll();
    }
}
