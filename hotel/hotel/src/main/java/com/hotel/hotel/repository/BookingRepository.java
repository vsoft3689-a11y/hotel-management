package com.hotel.hotel.repository;

import com.hotel.hotel.entity.Booking;
import com.hotel.hotel.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    // 🔹 Get all bookings made by a specific user
    List<Booking> findByUser(User user);
}
