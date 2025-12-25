package codeAlpha_HotelReservationSystem;

import java.time.LocalDate;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class HotelReservationSystem {

    private static Hotel hotel;
    private static Scanner scanner;
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        hotel = new Hotel("CodeAlpha Grand Hotel");
        
        displayWelcome();
        
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;
                case 2:
                    viewRoomsByCategory();
                    break;
                case 3:
                    makeReservation();
                    break;
                case 4:
                    viewReservation();
                    break;
                case 5:
                    cancelReservation();
                    break;
                case 6:
                    processPayment();
                    break;
                case 7:
                    viewAllReservations();
                    break;
                case 8:
                    displayHotelStats();
                    break;
                case 9:
                    System.out.println("\n╔════════════════════════════════════════╗");
                    System.out.println("║   Thank you for using our system!     ║");
                    System.out.println("║   Developed by: Bismark Mankata        ║");
                    System.out.println("║   CodeAlpha Java Internship            ║");
                    System.out.println("╚════════════════════════════════════════╝\n");
                    running = false;
                    break;
                default:
                    System.out.println("\n✗ Invalid choice! Please try again.\n");
            }
        }
        
        scanner.close();
    }

    private static void displayWelcome() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║                                        ║");
        System.out.println("║   HOTEL RESERVATION SYSTEM             ║");
        System.out.println("║   CodeAlpha Grand Hotel                ║");
        System.out.println("║                                        ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("   Welcome to our booking system! 🏨\n");
    }

    private static void displayMainMenu() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║           MAIN MENU                    ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 1. View Available Rooms                ║");
        System.out.println("║ 2. View Rooms by Category              ║");
        System.out.println("║ 3. Make a Reservation                  ║");
        System.out.println("║ 4. View Reservation Details            ║");
        System.out.println("║ 5. Cancel Reservation                  ║");
        System.out.println("║ 6. Process Payment                     ║");
        System.out.println("║ 7. View All Reservations               ║");
        System.out.println("║ 8. Hotel Statistics                    ║");
        System.out.println("║ 9. Exit                                ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    private static void viewAvailableRooms() {
        hotel.displayAvailableRooms();
    }

    private static void viewRoomsByCategory() {
        hotel.displayRoomsByCategory();
    }

    private static void makeReservation() {
        System.out.println("\n========== NEW RESERVATION ==========");
        
        // Customer details
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Customer Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Customer Phone: ");
        String phone = scanner.nextLine();
        
        String customerId = "CUST" + System.currentTimeMillis();
        Customer customer = new Customer(customerId, name, email, phone);
        
        // Show available rooms
        hotel.displayAvailableRooms();
        
        // Room selection
        int roomNumber = getIntInput("Enter Room Number: ");
        
        // Dates
        LocalDate checkIn = getDateInput("Enter Check-in Date (yyyy-MM-dd): ");
        LocalDate checkOut = getDateInput("Enter Check-out Date (yyyy-MM-dd): ");
        
        if (checkIn == null || checkOut == null) {
            System.out.println("\n✗ Invalid date format! Reservation cancelled.");
            return;
        }
        
        // Create reservation
        Reservation reservation = hotel.makeReservation(customer, roomNumber, checkIn, checkOut);
        
        if (reservation != null) {
            System.out.println("Note: Please complete payment to confirm your booking.");
        }
    }

    private static void viewReservation() {
        System.out.print("\nEnter Reservation ID: ");
        String reservationId = scanner.nextLine();
        
        Reservation reservation = hotel.findReservation(reservationId);
        
        if (reservation != null) {
            reservation.displayReservationDetails();
        } else {
            System.out.println("\n✗ Reservation not found!");
        }
    }

    private static void cancelReservation() {
        System.out.print("\nEnter Reservation ID to cancel: ");
        String reservationId = scanner.nextLine();
        
        hotel.cancelReservation(reservationId);
    }

    private static void processPayment() {
        System.out.print("\nEnter Reservation ID: ");
        String reservationId = scanner.nextLine();
        
        Reservation reservation = hotel.findReservation(reservationId);
        
        if (reservation == null) {
            System.out.println("\n✗ Reservation not found!");
            return;
        }
        
        if (reservation.isPaid()) {
            System.out.println("\n✗ Payment already completed for this reservation!");
            return;
        }
        
        reservation.displayReservationDetails();
        
        System.out.print("Confirm payment of $" + reservation.getTotalCost() + "? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            reservation.processPayment();
            System.out.println("✓ Booking confirmed! Enjoy your stay!");
        } else {
            System.out.println("Payment cancelled.");
        }
    }

    private static void viewAllReservations() {
        hotel.viewAllReservations();
    }

    private static void displayHotelStats() {
        System.out.println("\n========== HOTEL STATISTICS ==========");
        System.out.println("Hotel Name: " + hotel.getHotelName());
        System.out.println("Total Rooms: " + hotel.getTotalRooms());
        System.out.println("Available Rooms: " + hotel.getAvailableRoomsCount());
        System.out.println("Occupied Rooms: " + (hotel.getTotalRooms() - hotel.getAvailableRoomsCount()));
        System.out.println("======================================\n");
    }

    // Helper method to get integer input
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a number.");
            }
        }
    }

    // Helper method to get date input
    private static LocalDate getDateInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String dateStr = scanner.nextLine();
                return LocalDate.parse(dateStr, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("✗ Invalid date format! Use yyyy-MM-dd (e.g., 2025-12-25)");
                System.out.print("Try again? (yes/no): ");
                String retry = scanner.nextLine();
                if (!retry.equalsIgnoreCase("yes")) {
                    return null;
                }
            }
        }
    }
}