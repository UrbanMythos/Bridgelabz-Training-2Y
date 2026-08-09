import java.util.*;
public class ConvertKilometerstoMiles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the distance in Kilometers: ");
        double K = sc.nextDouble();

        double M = K * 0.621371;
        System.out.println("The distance in Miles is: "+ M);
    }
}
