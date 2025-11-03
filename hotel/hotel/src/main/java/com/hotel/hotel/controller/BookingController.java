package com.hotel.hotel.controller;

import com.hotel.hotel.dto.BookingRequest;
import com.hotel.hotel.entity.Booking;
import com.hotel.hotel.entity.Room;
import com.hotel.hotel.entity.User;
import com.hotel.hotel.repository.BookingRepository;
import com.hotel.hotel.repository.RoomRepository;
import com.hotel.hotel.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private UserRepository userRepository;

    // 1. Create booking
    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody BookingRequest bookingRequest) {
        if (bookingRequest.getUserId() == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "User ID missing"));
        }

        Optional<Room> roomOpt = roomRepository.findById(bookingRequest.getRoomId());
        if (!roomOpt.isPresent())
            return ResponseEntity.badRequest().body(Map.of("message", "Room not found"));

        Room room = roomOpt.get();
        if (!"available".equalsIgnoreCase(room.getStatus()))
            return ResponseEntity.status(409).body(Map.of("message", "Room not available"));

        Optional<User> userOpt = userRepository.findById(bookingRequest.getUserId());
        if (!userOpt.isPresent())
            return ResponseEntity.badRequest().body(Map.of("message", "User not found"));

        User user = userOpt.get();

        long days = ChronoUnit.DAYS.between(bookingRequest.getCheckIn(), bookingRequest.getCheckOut());
        if (days <= 0) days = 1;
        double totalPrice = days * room.getPrice();

        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setUser(user);
        booking.setCheckIn(bookingRequest.getCheckIn());
        booking.setCheckOut(bookingRequest.getCheckOut());
        booking.setStatus("booked");
        booking.setTotalPrice(totalPrice);

        room.setStatus("booked");
        roomRepository.save(room);
        bookingRepository.save(booking);

        return ResponseEntity.ok(Map.of(
                "message", "Booking successful",
                "bookingId", booking.getId(),
                "totalPrice", booking.getTotalPrice()
        ));
    }

    // 2. Get all bookings (Admin)
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingRepository.findAll());
    }

    // 3. Get bookings by username (Customer)
    @GetMapping("/user/{username}")
    public ResponseEntity<?> getBookingsByUser(@PathVariable String username) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (!userOpt.isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "User not found"));
        }
        List<Booking> bookings = bookingRepository.findByUser(userOpt.get());
        return ResponseEntity.ok(bookings);
    }

    // 4. Cancel booking (set status cancelled + free room)
    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<?> cancelBooking(@PathVariable Long bookingId) {
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (!bookingOpt.isPresent()) {
            return ResponseEntity.status(404).body(Map.of("message", "Booking not found"));
        }

        Booking booking = bookingOpt.get();
        booking.setStatus("cancelled");

        Room room = booking.getRoom();
        if (room != null) {
            room.setStatus("available");
            roomRepository.save(room);
        }

        bookingRepository.save(booking);
        return ResponseEntity.ok(Map.of("message", "Booking cancelled successfully"));
    }

    // 5. Delete booking (Admin) + free room
    @DeleteMapping("/{bookingId}")
    public ResponseEntity<?> deleteBooking(@PathVariable Long bookingId) {
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (!bookingOpt.isPresent()) {
            return ResponseEntity.status(404).body(Map.of("message", "Booking not found"));
        }

        Booking booking = bookingOpt.get();
        Room room = booking.getRoom();
        if (room != null) {
            room.setStatus("available"); // Free the room
            roomRepository.save(room);
        }

        bookingRepository.delete(booking); // Actually delete booking
        return ResponseEntity.ok(Map.of("message", "Booking deleted successfully"));
    }
}
