import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class RoundDecimal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        double input = scanner.nextDouble();
        
        System.out.print("Enter decimal places (n): ");
        int n = scanner.nextInt();

        
        BigDecimal bd = new BigDecimal(Double.toString(input));
        bd = bd.setScale(n, RoundingMode.HALF_UP);
        
        System.out.println("Rounded Result: " + bd);
    }
}
