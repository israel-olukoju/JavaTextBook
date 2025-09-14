import java.util.Scanner;

public class ComputeAreaWithConsoleInput {
    public static void main(String[] args) {
        // A scanner object
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter a radius
        System.out.print("Algorithm to solve the area of a circle " + "\nEnter a number for radius: ");
        double radius = input.nextDouble();

        // Compute area
        double area = radius * radius * Math.PI;

        // Display results
        System.out.println("The area of the circle with radius " + radius + " is " + area);
    }
}
