import java.util.*;
class AverageOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        long sum = 0;
        for (int i = 0; i < n; i++) { a[i] = sc.nextInt(); sum += a[i]; }
        System.out.println(n == 0 ? 0.0 : (double) sum / n);
    }
}
