import java.util.*;
class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long expected = (long) n * (n + 1) / 2, actual = 0;
        for (int i = 0; i < n; i++) actual += sc.nextInt();
        System.out.println(expected - actual);
    }
}
