package codeAlpha_HotelReservationSystem;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservation {
    private String reservationId;
    private Customer customer;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalCost;
    private boolean isPaid;

    // Constructor
    public Reservation(String reservationId, Customer customer, Room room, 
                      LocalDate checkInDate, LocalDate checkOutDate) {
        this.reservationId = reservationId;
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalCost = calculateTotalCost();
        this.isPaid = false;
    }

    // Calculate total cost based on number of nights
    private double calculateTotalCost() {
        long nights = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        return nights * room.getPricePerNight();
    }

    // Getters
    public String getReservationId() {
        return reservationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public boolean isPaid() {
        return isPaid;
    }

    // Process payment
    public void processPayment() {
        this.isPaid = true;
        System.out.println("Payment of $" + totalCost + " processed successfully!");
    }

    // Get number of nights
    public long getNumberOfNights() {
        return ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }

    // Display reservation details
    public void displayReservationDetails() {
        System.out.println("\n========== RESERVATION DETAILS ==========");
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Room: " + room.getRoomNumber() + " (" + room.getRoomType() + ")");
        System.out.println("Check-in: " + checkInDate);
        System.out.println("Check-out: " + checkOutDate);
        System.out.println("Number of nights: " + getNumberOfNights());
        System.out.println("Total Cost: $" + totalCost);
        System.out.println("Payment Status: " + (isPaid ? "Paid" : "Pending"));
        System.out.println("=========================================\n");
    }

    @Override
    public String toString() {
        return "Reservation " + reservationId + " - " + customer.getName() + 
               " - Room " + room.getRoomNumber();
    }
}