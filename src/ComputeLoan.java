import java.util.Scanner;

public class ComputeLoan {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for annual rate, e.g, 7.2%, 5.5%
        System.out.print("Enter annual rate, e.g, 7.2%, 5.5%: ");
        double annualInterestRate = input.nextDouble();

        // Obtain monthly interest rate
        double monthlyInterestRate = annualInterestRate / 1200; // 12 month * 100% = 1200

        // Enter number of years
        System.out.print("Enter number of years as an integer, e.g 2,3,5: ");
        int numberOfYear = input.nextInt();

        // Enter loan amount
        System.out.print("Enter loan amount, e.g 10000, 2000.05: ");
        double loanAmount = input.nextDouble();

        // Calculate payment
        double monthlyPayment = loanAmount * monthlyInterestRate / (1 - 1 / Math.pow(1 + monthlyInterestRate, numberOfYear * 12));

        // Total payment
        double totalPayment = monthlyPayment * numberOfYear * 12;

        // Display
        System.out.println("The monthly payment is $" + (int) (monthlyPayment * 100) / 100.0);
        System.out.println("The total payment is $" + (int) (totalPayment * 100) / 100.0);
    }
}
