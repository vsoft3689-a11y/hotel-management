package com.hotel.hotel.repository;

import com.hotel.hotel.entity.Room;
import com.hotel.hotel.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHotelAndStatus(Hotel hotel, String status);
}
