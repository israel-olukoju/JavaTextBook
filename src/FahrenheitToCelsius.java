import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Prompt the user to input
        System.out.print("Enter a degree in fahrenheit: ");
        double fahrenheit = input.nextDouble();

        // Fahrenheit to celsius
        double celsius = (5.0 / 9) * (fahrenheit - 32);

        // Display
        System.out.println("Fahrenheit " + fahrenheit + " is " + celsius + " in celsius");
    }
}
