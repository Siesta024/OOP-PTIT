import java.util.*;

public class khaibaopoint {
    static class point {
        private double x, y;

        public point() {
            this.x = 0;
            this.y = 0;
        }

        public point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public point(point p) {
            this.x = p.x;
            this.y = p.y;
        }

        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }

        public double distance(point p) {
            double dx = this.x - p.x;
            double dy = this.y - p.y;
            return Math.sqrt(dx * dx + dy * dy);
        }

        public static double distance(point p1, point p2) {
            double dx = p1.x - p2.x;
            double dy = p1.y - p2.y;
            return Math.sqrt(dx * dx + dy * dy);
        }
        
        @Override 
        public String toString() {
            return x + " " + y;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            point x = new point(sc.nextDouble(), sc.nextDouble());
            point y = new point(sc.nextDouble(), sc.nextDouble());

            System.out.printf("%.4f\n", x.distance(y));
        }
    }
}
