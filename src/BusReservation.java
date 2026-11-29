import java.util.Scanner;

public class BusReservation {

    static Scanner sc = new Scanner(System.in);

    static int totalSeats = 20;

    static String[] seats = new String[totalSeats];
    static String[] passengerNames = new String[totalSeats];
    static int[] passengerAges = new int[totalSeats];

    // Initialize all seats as available
    static void initializeSeats() {
        for (int i = 0; i < totalSeats; i++) {
            seats[i] = "Available";
        }
    }

    // Feature 1: Display bus seat layout and availability
    static void displaySeats() {

        System.out.println("\n===== BUS SEAT LAYOUT =====");

        for (int i = 0; i < totalSeats; i++) {

            if (seats[i].equals("Available")) {
                System.out.print("[ " + (i + 1) + " ] ");
            } else {
                System.out.print("[ X ] ");
            }

            if ((i + 1) % 4 == 0) {
                System.out.println();
            }
        }

        System.out.println("\nX = Booked");
        System.out.println("Numbers = Available seats");
    }

    // Feature 2 and 3: Book seat and prevent duplicate booking
    static void bookSeat() {

        displaySeats();

        System.out.print("\nEnter seat number to book: ");
        int seatNumber = sc.nextInt();
        sc.nextLine();

        // Check valid seat number
        if (seatNumber < 1 || seatNumber > totalSeats) {
            System.out.println("Invalid seat number!");
            return;
        }

        int index = seatNumber - 1;

        // Prevent duplicate booking
        if (seats[index].equals("Booked")) {
            System.out.println("Sorry! This seat is already booked.");
            return;
        }

        // Get passenger details
        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();

        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();

        // Store passenger details
        seats[index] = "Booked";
        passengerNames[index] = name;
        passengerAges[index] = age;

        System.out.println("\nSeat booked successfully!");
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Passenger Name: " + name);
        System.out.println("Passenger Age: " + age);
    }

    // Main method
    public static void main(String[] args) {

        initializeSeats();

        int choice;

        do {
            System.out.println("\n===== BUS RESERVATION SIMULATOR =====");
            System.out.println("1. Display Seat Layout");
            System.out.println("2. Book a Seat");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Calculate Fare");
            System.out.println("5. Generate Ticket");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displaySeats();
                    break;

                case 2:
                    bookSeat();
                    break;
                case 3:
                	Cancellation.cancelReservation();
                	break;
                case 4:
                	FareCalculator.calculateFare();
                	break;
                case 5:
                	TicketGenerator.generateTicket();
                	break;
                case 6:
                    System.out.println("Thank you for using Bus Reservation Simulator!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}