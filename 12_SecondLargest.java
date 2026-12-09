import java.util.*;
class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Integer largest = null, second = null;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (largest == null || x > largest) { second = largest; largest = x; }
            else if (x != largest && (second == null || x > second)) second = x;
        }
        System.out.println(second == null ? "Not found" : second);
    }
}
