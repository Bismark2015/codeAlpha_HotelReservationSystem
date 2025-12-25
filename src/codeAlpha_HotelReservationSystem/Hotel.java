package codeAlpha_HotelReservationSystem;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String hotelName;
    private List<Room> rooms;
    private List<Reservation> reservations;
    private int reservationCounter;

    // Constructor
    public Hotel(String hotelName) {
        this.hotelName = hotelName;
        this.rooms = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.reservationCounter = 1000;
        initializeRooms();
    }

    // Initialize hotel with rooms
    private void initializeRooms() {
        // Standard Rooms (101-105)
        for (int i = 101; i <= 105; i++) {
            rooms.add(new Room(i, "Standard", 100.0));
        }
        // Deluxe Rooms (201-205)
        for (int i = 201; i <= 205; i++) {
            rooms.add(new Room(i, "Deluxe", 150.0));
        }
        // Suite Rooms (301-303)
        for (int i = 301; i <= 303; i++) {
            rooms.add(new Room(i, "Suite", 250.0));
        }
    }

    // Search available rooms by type
    public List<Room> searchAvailableRooms(String roomType) {
        List<Room> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable() && 
                (roomType.equalsIgnoreCase("All") || room.getRoomType().equalsIgnoreCase(roomType))) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }

    // Display all available rooms
    public void displayAvailableRooms() {
        System.out.println("\n========== AVAILABLE ROOMS ==========");
        boolean found = false;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                room.displayRoomInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No rooms available at the moment.");
        }
        System.out.println("=====================================\n");
    }

    // Display rooms by category
    public void displayRoomsByCategory() {
        System.out.println("\n========== ROOM CATEGORIES ==========");
        System.out.println("\n--- STANDARD ROOMS ($100/night) ---");
        displayRoomsByType("Standard");
        System.out.println("\n--- DELUXE ROOMS ($150/night) ---");
        displayRoomsByType("Deluxe");
        System.out.println("\n--- SUITE ROOMS ($250/night) ---");
        displayRoomsByType("Suite");
        System.out.println("=====================================\n");
    }

    private void displayRoomsByType(String type) {
        for (Room room : rooms) {
            if (room.getRoomType().equalsIgnoreCase(type)) {
                room.displayRoomInfo();
            }
        }
    }

    // Find room by number
    public Room findRoomByNumber(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    // Make a reservation
    public Reservation makeReservation(Customer customer, int roomNumber, 
                                      LocalDate checkIn, LocalDate checkOut) {
        Room room = findRoomByNumber(roomNumber);
        
        if (room == null) {
            System.out.println("Room not found!");
            return null;
        }
        
        if (!room.isAvailable()) {
            System.out.println("Room is not available!");
            return null;
        }
        
        if (checkOut.isBefore(checkIn) || checkOut.isEqual(checkIn)) {
            System.out.println("Invalid dates! Check-out must be after check-in.");
            return null;
        }

        String reservationId = "RES" + (reservationCounter++);
        Reservation reservation = new Reservation(reservationId, customer, room, checkIn, checkOut);
        
        room.setAvailable(false);
        reservations.add(reservation);
        
        System.out.println("\n✓ Reservation created successfully!");
        reservation.displayReservationDetails();
        
        return reservation;
    }

    // Cancel reservation
    public boolean cancelReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationId().equals(reservationId)) {
                reservation.getRoom().setAvailable(true);
                reservations.remove(reservation);
                System.out.println("\n✓ Reservation " + reservationId + " cancelled successfully!");
                return true;
            }
        }
        System.out.println("\n✗ Reservation not found!");
        return false;
    }

    // View all reservations
    public void viewAllReservations() {
        if (reservations.isEmpty()) {
            System.out.println("\nNo reservations found.");
            return;
        }
        
        System.out.println("\n========== ALL RESERVATIONS ==========");
        for (Reservation reservation : reservations) {
            reservation.displayReservationDetails();
        }
    }

    // Find reservation by ID
    public Reservation findReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationId().equals(reservationId)) {
                return reservation;
            }
        }
        return null;
    }

    // Get hotel name
    public String getHotelName() {
        return hotelName;
    }

    // Get total rooms
    public int getTotalRooms() {
        return rooms.size();
    }

    // Get available rooms count
    public int getAvailableRoomsCount() {
        int count = 0;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                count++;
            }
        }
        return count;
    }
}