import java.util.*;

public class dcemail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = Integer.parseInt(sc.nextLine());
        Map<String, Integer> m = new HashMap<>();

        while(t-- > 0) {
            String[] l = sc.nextLine().trim().split("\\s+");

            StringBuilder sb = new StringBuilder();
            int n = l.length;
            sb.append(l[n-1].toLowerCase());

            for (int i = 0; i < n - 1; i++) {
                sb.append(Character.toLowerCase(l[i].charAt(0)));
            }
            String baseEmail = sb.toString();
            int count = m.getOrDefault(baseEmail, 0) + 1;
            m.put(baseEmail, count);

            if (count > 1) {
                sb.append(count);
            }

            sb.append("@ptit.edu.vn");

            System.out.println(sb);
        }
    }
}
