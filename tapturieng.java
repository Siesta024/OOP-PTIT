import java.util.*;

public class tapturieng {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String l1 = sc.nextLine().trim();
            String l2 = sc.nextLine().trim();

            Set<String> s1 = new TreeSet<>();
            Set<String> s2 = new HashSet<>();

            if (!l1.isEmpty()) {
                s1.addAll(Arrays.asList(l1.split("\\s+")));
            }

            if (!l2.isEmpty()) {
                s2.addAll(Arrays.asList(l2.split("\\s+")));
            }

            s1.removeAll(s2);

            System.out.println(String.join(" ", s1));
        }
    }
}
