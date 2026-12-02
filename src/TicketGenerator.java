
public class TicketGenerator {

    static void generateTicket() {

        System.out.println("\n===== GENERATE BUS TICKET =====");

        System.out.print("Enter booked seat number: ");

        int seatNumber = BusReservation.sc.nextInt();

        if (seatNumber < 1 || seatNumber > BusReservation.totalSeats) {
            System.out.println("Invalid seat number!");
            return;
        }

        int index = seatNumber - 1;

        if (BusReservation.seats[index].equals("Available")) {
            System.out.println("This seat is not booked!");
            return;
        }

        System.out.println("\n========== BUS TICKET ==========");
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Passenger Name: " +
                BusReservation.passengerNames[index]);
        System.out.println("Passenger Age: " +
                BusReservation.passengerAges[index]);
        System.out.println("Ticket Fare: Rs. " +
                BusReservation.passengerFares[index]);
        System.out.println("Booking Status: Confirmed");
        System.out.println("================================");
        System.out.println("Have a safe journey!");

    }
}
