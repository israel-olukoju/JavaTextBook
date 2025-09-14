import java.util.Scanner;

public class ComputeAreaWithConstant {
    public static void main (String[] args) {
        final double PI = 3.14159; /* Declared constant i.e
                                    (the variable can't be
                                    used to reassign value
                                    because of the "final")*/
        // Object Scanner
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter a radius
        System.out.print("Enter a number for radius: ");
        double radius = input.nextDouble();

        // Compute Area
        double area = radius * radius * PI;

        // Display result
        System.out.println("The area for the circle of radius " + radius + " is " + area);
    }
}
