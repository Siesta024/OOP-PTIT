import java.util.*;

public class kbaolopsv {
    public static String chday(String s) {
        String[] l = s.split("/");
        return String.format("%02d/%02d/%04d", Integer.parseInt(l[0]), Integer.parseInt(l[1]), Integer.parseInt(l[2]));
    }

    public static class sv {
        private String m, n, c, d;
        private double g;

        public sv(int msv, String name, String cl, String day, double gpa) {
            m = "B20DCCN" + String.format("%03d", msv);
            n = name;
            c = cl;
            d = chday(day);
            g = gpa;
        }

        @Override 
        public String toString() {
            return m + " " + n + " " + c + " " + d + " " + String.format("%.2f", g);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        sv a = new sv(1, sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble());

        System.out.println(a);
    }
}
