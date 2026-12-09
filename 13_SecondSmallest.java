import java.util.*;
class SecondSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Integer smallest = null, second = null;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (smallest == null || x < smallest) { second = smallest; smallest = x; }
            else if (x != smallest && (second == null || x < second)) second = x;
        }
        System.out.println(second == null ? "Not found" : second);
    }
}
