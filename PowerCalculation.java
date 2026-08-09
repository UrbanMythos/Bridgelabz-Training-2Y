import java.util.*;
public class PowerCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Base Value: ");
        int B = sc.nextInt();
        System.out.print("Enter the Power: ");
        int P = sc.nextInt();

        int Ans = 1;

        for(int i=1;i<=P;i++){
            Ans = Ans*B;
        }
        System.out.println(Ans);
    }
}
