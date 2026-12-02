
public class Cancellation {
	

	    static void cancelReservation() {

	        System.out.println("\n===== CANCEL RESERVATION =====");

	        System.out.print("Enter seat number to cancel: ");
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

	        System.out.println("Passenger Name: " +
	                BusReservation.passengerNames[index]);

	        BusReservation.seats[index] = "Available";
	        BusReservation.passengerNames[index] = null;
	        BusReservation.passengerAges[index] = 0;
	        BusReservation.passengerFares[index] = 0;

	        System.out.println("Reservation cancelled successfully!");
	        System.out.println("Seat " + seatNumber + " is now available.");
	    }
	}

