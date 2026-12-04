import java.util.*;

public class khaibaolonthisinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        String d = sc.nextLine();

        Double a = Double.parseDouble(sc.nextLine());
        Double b = Double.parseDouble(sc.nextLine());
        Double c = Double.parseDouble(sc.nextLine());

        System.out.printf("%s %s %.1f", name, d, a + b + c);
    }
}
