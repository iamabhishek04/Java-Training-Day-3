import java.util.*;
class PairWithGivenSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int target = sc.nextInt();
        Map<Integer, Integer> seen = new HashMap<>();
        for (int x : a) {
            int need = target - x;
            if (seen.containsKey(need)) {
                System.out.println(need + " " + x);
                return;
            }
            seen.put(x, 1);
        }
        System.out.println("No pair found");
    }
}
