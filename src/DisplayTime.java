import java.util.Scanner;

public class DisplayTime {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       // Prompt the user to input integer
        System.out.print("Enter an integer for seconds: ");
        int seconds = input.nextInt();

        int minutes = seconds / 60; // Find minutes per seconds
        int remainingSeconds = seconds % 60; // Find the remaining seconds

        //Display
        System.out.println(seconds + " seconds is " + minutes + " minutes and " + remainingSeconds + " seconds");
    }
}
