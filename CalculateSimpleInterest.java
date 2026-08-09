import java.util.*;
public class CalculateSimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Principal Amount: ");
        int P = sc.nextInt();
        System.out.print("Enter the Rate of Interest: ");
        int R = sc.nextInt();
        System.out.print("Enter Time in years: ");
        double T = sc.nextDouble();

        double SI =(P * R * T) / 100;
        System.out.println("The Simple Interest is: "+ SI);
    }
}
