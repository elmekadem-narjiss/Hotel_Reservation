package com.skypay.hotelreservation.entities;

public class Room {
    private final int number;
    private RoomType type;
    private int pricePerNight;

    public Room(int number, RoomType type, int pricePerNight) {
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price per night must be positive");
        }
        this.number = number;
        this.type = type;
        this.pricePerNight = pricePerNight;
    }

    public int getNumber() {
        return number;
    }

    public RoomType getType() {
        return type;
    }

    public void setType(RoomType type) {
        this.type = type;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(int pricePerNight) {
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price per night must be positive");
        }
        this.pricePerNight = pricePerNight;
    }

    @Override
    public String toString() {
        return "Room Number: " + number + ", Type: " + type + ", Price/Night: " + pricePerNight;
    }
}
