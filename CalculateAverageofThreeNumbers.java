import java.util.*;;
public class CalculateAverageofThreeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the First number: ");
        double Num1 = sc.nextDouble();
        System.out.print("Enter the Second number: ");
        double Num2 = sc.nextDouble();
        System.out.print("Enter the Third number: ");
        double Num3 = sc.nextDouble();

        double Avg = (Num1+Num2+Num3)/3;
        System.out.println("The Average of these three number is:" +Avg);
    }
}
