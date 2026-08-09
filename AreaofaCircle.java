import java.util.*;
public class AreaofaCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Radius of the Circle: ");
        double R = sc.nextDouble();

        double Area = 3.14*R*R;
        System.out.println("The Area of the Circle is: "+Area);
    }
}
