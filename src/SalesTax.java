import java.util.Scanner;

public class SalesTax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for input purchase amount
        System.out.print("Enter purchase amount: ");
        double purchaseAmount = input.nextDouble();
        // Tax for the purchase amount
        double tax = purchaseAmount * 0.06;

        // Display
        System.out.println("Sales tax is $" + (int)(tax * 100) / 100.0);
    }
}
