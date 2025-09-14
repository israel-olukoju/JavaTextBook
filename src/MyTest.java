import java.util.Scanner;

public class MyTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        /* Variables can be stored with the same data type
        * if they have the same function*/
        int number1, number2, number3;

        System.out.println("Enter three numbers: ");
        number1 = input.nextInt();
        number2 = input.nextInt();
        number3 = input.nextInt();

        System.out.println(number1 + " " + number2 + " " + number3);

    }
}
