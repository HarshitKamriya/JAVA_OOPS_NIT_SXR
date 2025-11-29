import java.util.InputMismatchException;
import java.util.Scanner;

// Custom Exception for Seat Not Available
class SeatNotAvailableException extends Exception {
    public SeatNotAvailableException(String message) {
        super(message);
    }
}

// Train Booking System
class TrainBookingSystem {
    private int totalSeats;
    private int bookedSeats = 0;

    // Constructor
    public TrainBookingSystem(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    // Method to book a seat
    public void bookSeat() throws SeatNotAvailableException {
        if (bookedSeats >= totalSeats) {
            throw new SeatNotAvailableException("All seats are full! Booking failed.");
        }
        bookedSeats++;
        System.out.println("Seat booked successfully! Seats remaining: " + (totalSeats - bookedSeats));
    }

    public int getBookedSeats() {
        return bookedSeats;
    }

    public int getRemainingSeats() {
        return totalSeats - bookedSeats;
    }
}

// Main class
public class Main5 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner sc = new Scanner(System.in);
        TrainBookingSystem train = new TrainBookingSystem(5); // Total 5 seats
        int attempts = 0;

        while (true) {
            System.out.println("\nChoose an option: 1-Book Seat  2-Check Remaining Seats  3-Exit");
            try {
                attempts++;
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        train.bookSeat();
                        break;

                    case 2:
                        System.out.println("Seats remaining: " + train.getRemainingSeats());
                        break;

                    case 3:
                        System.out.println("Exiting booking system.");
                        return;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } catch (SeatNotAvailableException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number!");
                sc.nextLine(); // Clear buffer
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            } finally {
                System.out.println("Booking attempt number: " + attempts);
            }
        }
    }
}
