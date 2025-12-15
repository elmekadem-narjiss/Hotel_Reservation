package com.skypay.hotelreservation.service;

import com.skypay.hotelreservation.entities.Booking;
import com.skypay.hotelreservation.entities.Room;
import com.skypay.hotelreservation.entities.RoomType;
import com.skypay.hotelreservation.entities.User;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class Service {
    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();

    public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
        if (roomNumber <= 0) {
            throw new IllegalArgumentException("Room number must be positive");
        }
        if (roomType == null) {
            throw new IllegalArgumentException("Room type cannot be null");
        }
        // Find existing room
        for (Room room : rooms) {
            if (room.getNumber() == roomNumber) {
                room.setType(roomType);
                room.setPricePerNight(roomPricePerNight);
                return;
            }
        }
        // Create new if not found
        rooms.add(new Room(roomNumber, roomType, roomPricePerNight));
    }


    public void setUser(int userId, int balance) {
        if (userId <= 0) {
            throw new IllegalArgumentException("User ID must be positive");
        }
        // Find existing user
        for (User user : users) {
            if (user.getId() == userId) {
                user.setBalance(balance);
                return;
            }
        }
        // Create new if not found
        users.add(new User(userId, balance));
    }

    public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {
        if (checkIn == null || checkOut == null) {
            throw new IllegalArgumentException("Dates cannot be null");
        }
        // Normalize dates to ignore time
        Calendar calIn = Calendar.getInstance();
        calIn.setTime(checkIn);
        calIn.set(Calendar.HOUR_OF_DAY, 0);
        calIn.set(Calendar.MINUTE, 0);
        calIn.set(Calendar.SECOND, 0);
        calIn.set(Calendar.MILLISECOND, 0);
        Date normalizedCheckIn = calIn.getTime();

        Calendar calOut = Calendar.getInstance();
        calOut.setTime(checkOut);
        calOut.set(Calendar.HOUR_OF_DAY, 0);
        calOut.set(Calendar.MINUTE, 0);
        calOut.set(Calendar.SECOND, 0);
        calOut.set(Calendar.MILLISECOND, 0);
        Date normalizedCheckOut = calOut.getTime();

        if (!normalizedCheckOut.after(normalizedCheckIn)) {
            throw new IllegalArgumentException("Check-out must be after check-in");
        }

        // Calculate nights (days between)
        long diffMillis = normalizedCheckOut.getTime() - normalizedCheckIn.getTime();
        int nights = (int) (diffMillis / (1000 * 60 * 60 * 24));

        // Find user
        User user = null;
        for (User u : users) {
            if (u.getId() == userId) {
                user = u;
                break;
            }
        }
        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        // Find room
        Room room = null;
        for (Room r : rooms) {
            if (r.getNumber() == roomNumber) {
                room = r;
                break;
            }
        }
        if (room == null) {
            throw new IllegalArgumentException("Room not found");
        }

        int cost = nights * room.getPricePerNight();
        if (user.getBalance() < cost) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        // Check availability (no overlap)
        for (Booking b : bookings) {
            if (b.getRoomNumber() == roomNumber) {
                if (!(normalizedCheckOut.before(b.getCheckIn()) || normalizedCheckIn.after(b.getCheckOut()))) {
                    throw new IllegalArgumentException("Room not available for the period");
                }
            }
        }

        // Book: snapshot and update
        int balanceAtBooking = user.getBalance();
        Booking booking = new Booking(userId, roomNumber, normalizedCheckIn, normalizedCheckOut,
                room.getType(), room.getPricePerNight(),
                balanceAtBooking, cost);
        bookings.add(booking);
        user.setBalance(user.getBalance() - cost);
    }

    public void printAll() {
        System.out.println("Rooms (latest to oldest):");
        for (int i = rooms.size() - 1; i >= 0; i--) {
            System.out.println(rooms.get(i));
        }
        System.out.println("Bookings (latest to oldest):");
        for (int i = bookings.size() - 1; i >= 0; i--) {
            System.out.println(bookings.get(i));
        }
    }

    public void printAllUsers() {
        System.out.println("Users (latest to oldest):");
        for (int i = users.size() - 1; i >= 0; i--) {
            System.out.println(users.get(i));
        }
    }
}
