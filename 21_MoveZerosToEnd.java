import java.util.*;
class MoveZerosToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int write = 0;
        for (int x : a) if (x != 0) a[write++] = x;
        while (write < n) a[write++] = 0;
        System.out.println(Arrays.toString(a));
    }
}
