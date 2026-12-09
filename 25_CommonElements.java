import java.util.*;
class CommonElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> first = new HashSet<>();
        for (int i = 0; i < n; i++) first.add(sc.nextInt());
        int m = sc.nextInt();
        Set<Integer> common = new TreeSet<>();
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            if (first.contains(x)) common.add(x);
        }
        System.out.println(common.isEmpty() ? "No common elements" : common);
    }
}
