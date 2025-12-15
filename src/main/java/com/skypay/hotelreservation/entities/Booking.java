package com.skypay.hotelreservation.entities;

import java.util.Date;

public class Booking {
    private final int userId;
    private final int roomNumber;
    private final Date checkIn;
    private final Date checkOut;
    private final RoomType roomTypeAtBooking;
    private final int roomPriceAtBooking;
    private final int userBalanceAtBooking;
    private final int totalCost;

    public Booking(int userId, int roomNumber, Date checkIn, Date checkOut,
                   RoomType roomTypeAtBooking, int roomPriceAtBooking,
                   int userBalanceAtBooking, int totalCost) {
        this.userId = userId;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.roomTypeAtBooking = roomTypeAtBooking;
        this.roomPriceAtBooking = roomPriceAtBooking;
        this.userBalanceAtBooking = userBalanceAtBooking;
        this.totalCost = totalCost;
    }

    // Getters for all fields (no setters, as booking is immutable once created)

    public int getUserId() {
        return userId;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }

    public RoomType getRoomTypeAtBooking() {
        return roomTypeAtBooking;
    }

    public int getRoomPriceAtBooking() {
        return roomPriceAtBooking;
    }

    public int getUserBalanceAtBooking() {
        return userBalanceAtBooking;
    }

    public int getTotalCost() {
        return totalCost;
    }

    @Override
    public String toString() {
        return "Booking: User ID=" + userId + ", Balance at booking=" + userBalanceAtBooking +
                ", Room Number=" + roomNumber + ", Type at booking=" + roomTypeAtBooking +
                ", Price/Night at booking=" + roomPriceAtBooking +
                ", CheckIn=" + checkIn + ", CheckOut=" + checkOut +
                ", Total Cost=" + totalCost;
    }
}
