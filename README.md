# Skypay Technical Test 2 - Hotel Reservation System

## Overview

This project implements a simplified Hotel Reservation System in Java as per the Skypay technical test requirements.

The system manages:
- *Rooms* (identified by number, with type and price per night)
- *Users* (identified by ID, with a balance)
- Bookings* (linking a user to a room for a specific period)

All data is stored in-memory using `ArrayList`s (no repositories or database as specified).

## Project Structure
1/- No, not recommended. Violates SRP (Single Responsibility Principle): one class handles rooms, users, bookings, and printing. Better: split into RoomService, UserService, BookingService for modularity and testability. OK for small test.

2/- Alternative: Make Room immutable; setRoom creates new Room instance (versioning). Recommendation: Keep snapshots in Booking (current approach). Simpler, efficient, decouples updates from history; no overkill for in-memory system.