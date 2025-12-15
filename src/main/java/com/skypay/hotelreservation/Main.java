package com.skypay.hotelreservation;

import com.skypay.hotelreservation.entities.RoomType;
import com.skypay.hotelreservation.service.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Main {
    public static void main(String[] args) throws ParseException {
        Service service = new Service();

        // Create rooms
        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setRoom(2, RoomType.JUNIOR, 2000);
        service.setRoom(3, RoomType.SUITE, 3000);

        // Create users
        service.setUser(1, 5000);
        service.setUser(2, 10000);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Bookings
        try {
            service.bookRoom(1, 2, sdf.parse("30/06/2026"), sdf.parse("07/07/2026"));  // Success
        } catch (IllegalArgumentException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }

        try {
            service.bookRoom(1, 2, sdf.parse("07/07/2026"), sdf.parse("30/06/2026"));  // Invalid dates
        } catch (IllegalArgumentException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }

        try {
            service.bookRoom(1, 1, sdf.parse("07/07/2026"), sdf.parse("08/07/2026"));  // Success
        } catch (IllegalArgumentException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }

        try {
            service.bookRoom(2, 1, sdf.parse("07/07/2026"), sdf.parse("09/07/2026"));  // Overlap
        } catch (IllegalArgumentException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }

        try {
            service.bookRoom(2, 3, sdf.parse("07/07/2026"), sdf.parse("08/07/2026"));  // Success
        } catch (IllegalArgumentException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }

        // Update room 1
        service.setRoom(1, RoomType.STANDARD, 1000);  // comme demandé

        // Prints
        service.printAll();
        service.printAllUsers();
    }
}