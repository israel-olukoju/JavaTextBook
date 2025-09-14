public class IncrementAndDecrementOperator {
    public static void main (String[] args) {
        int i = 10;
        int x = i++; // Post-increment: use first then add
        System.out.println(x);

        int j = 10;
        int y = ++j;
        System.out.println(y); // Pre-increment: add first then use

        int k = 10;
        int a = k--;
        System.out.println(a); // Post-decrement: use first then minus

        int l = 10;
        int b = --l;
        System.out.println(b); // Pre-decrement: minus first then use
    }
}
