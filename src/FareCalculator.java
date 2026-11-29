import java.util.Scanner;
public class FareCalculator {
			static void calculateFare() {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("\n===== FARE CALCULATION =====");

	        System.out.println("1. Mangalore to Udupi - Rs. 100");
	        System.out.println("2. Mangalore to Bangalore - Rs. 500");
	        System.out.println("3. Mangalore to Mysore - Rs. 350");
	        System.out.println("4. Mangalore to Kasaragod - Rs. 150");

	        System.out.print("Enter your destination choice: ");
	        int choice = sc.nextInt();

	        int fare = 0;

	        switch (choice) {

	            case 1:
	                fare = 100;
	                break;

	            case 2:
	                fare = 500;
	                break;

	            case 3:
	                fare = 350;
	                break;

	            case 4:
	                fare = 150;
	                break;

	            default:
	                System.out.println("Invalid destination!");
	                return;
	        }

	        System.out.println("Your ticket fare is Rs. " + fare);
	    }
}

