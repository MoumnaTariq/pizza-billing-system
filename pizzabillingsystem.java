
import java.util.Scanner;

public class pizzabillingsystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int basePrice = 0;
        String size = "";

       
        while (true) {
            System.out.print("Enter pizza size (small, medium, large): ");
            size = scanner.nextLine().toLowerCase();

            if (size.equals("small")) {
                basePrice = 100;
                break;
            } else if (size.equals("medium")) {
                basePrice = 200;
                break;
            } else if (size.equals("large")) {
                basePrice = 300;
                break;
            } else {
                System.out.println("Invalid! Try again.");
                continue;
            }
        }

        // Ask about pepperoni and validate
        while (true) {
            System.out.print("Do you want pepperoni? (yes/no): ");
            String pepperoni = scanner.nextLine().toLowerCase();

            if (pepperoni.equals("yes")) {
                if (size.equals("small")) {
                    basePrice += 30;
                } else {
                    basePrice += 50;
                }
                break;
            } else if (pepperoni.equals("no")) {
                break;
            } else {
                System.out.println("Invalid! Try again.");
                continue;
            }
        }

     
        while (true) {
            System.out.print("Do you want extra cheese? (yes/no): ");
            String cheese = scanner.nextLine().toLowerCase();

            if (cheese.equals("yes")) {
                basePrice += 20;
                break;
            } else if (cheese.equals("no")) {
                break;
            } else {
                System.out.println("Invalid! Try again.");
                continue;
            }
        }

        System.out.println("Your final bill is: " + basePrice + " rupees");
        scanner.close();
    }
}