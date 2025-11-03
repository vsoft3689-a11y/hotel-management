package com.hotel.hotel.dto;

import java.time.LocalDate;

public class BookingDTO {

    private Long id;
    private String username;      // User who booked
    private String hotelName;     // Hotel name
    private String roomName;      // Room name/number
    private LocalDate checkIn;
    private LocalDate checkOut;
    private Double totalPrice;
    private String status;

    public BookingDTO() {}

    public BookingDTO(Long id, String username, String hotelName, String roomName,
                      LocalDate checkIn, LocalDate checkOut,
                      Double totalPrice, String status) {
        this.id = id;
        this.username = username;
        this.hotelName = hotelName;
        this.roomName = roomName;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    // Getters
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getHotelName() { return hotelName; }
    public String getRoomName() { return roomName; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public Double getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setHotelName(String hotelName) { this.hotelName = hotelName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }
    public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
    public void setStatus(String status) { this.status = status; }
}
