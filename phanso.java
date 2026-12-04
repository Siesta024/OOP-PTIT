import java.util.*;

public class phanso {
    public static long gcd(long a, long b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static long lcm(long a, long b) {
        return a * b / gcd(a, b);
    }

    public static class fraction {
        private long num, deno;

        public fraction(long x, long y) {
            num = x;
            deno = y;
        }

        public String simplified() {
            long ucln = gcd(num, deno);
            long x = num / ucln;
            long y = deno / ucln;

            return x + "/" + y;
        } 

        public String sumfrac(fraction x) {
            long bc = lcm(this.deno, x.deno);
            long bc1 = bc / this.deno;
            long bc2 = bc / x.deno;
            long a = this.num * bc1 + x.num * bc2;
            long b = this.deno * bc1;

            return new fraction(a, b).simplified();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        fraction x = new fraction(sc.nextLong(), sc.nextLong());
        fraction y = new fraction(sc.nextLong(), sc.nextLong());

        System.out.println(x.sumfrac(y));
    }
}
