import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the item price: ");

        if (in.hasNextDouble()) {
            double price = in.nextDouble();
            in.nextLine();

            if (price < 0) {
                System.out.println("Invalid input: price cannot be negative.");
                return;
            }

            double shipping;
            if (price >= 100) {
                shipping = 0;
            } else {
                shipping = price * 0.02;
            }

            double total = price + shipping;
            System.out.printf("Shipping cost: $%.2f%n", shipping);
            System.out.printf("Total price:   $%.2f%n", total);
        } else {
            String bad = in.nextLine();
            System.out.println("Invalid input: " + bad);
        }
    }
}
