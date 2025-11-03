package com.hotel.hotel.dto;

import java.time.LocalDate;

public class BookingRequest {

    private Long roomId;
    private Long userId;
    private LocalDate checkIn;
    private LocalDate checkOut;

    // Getters
    public Long getRoomId() { return roomId; }
    public Long getUserId() { return userId; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }

    // Setters
    public void setRoomId(Long roomId) { this.roomId = roomId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }
}
