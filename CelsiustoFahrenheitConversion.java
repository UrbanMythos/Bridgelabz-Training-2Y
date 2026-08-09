import java.util.*;;
public class CelsiustoFahrenheitConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temp in Celsius: ");
        int C = sc.nextInt();

        int F = (C * 9/5) + 32;

        System.out.println("The temp in Fahrenhiet is: "+ F);
    }
}
