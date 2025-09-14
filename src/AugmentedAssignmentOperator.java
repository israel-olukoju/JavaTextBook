public class AugmentedAssignmentOperator {
    public static void main(String[] args) {
       double a = 65;
       a += a + 1;
        System.out.println(a);
        a = 6;
        a /= 2; // Augmented assignment operator
        System.out.println(a);
        a = 8;
        a %= 5;
        System.out.println(a);

    }
}
