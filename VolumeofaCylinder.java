import java.util.*;
public class VolumeofaCylinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Radius of Cylinder: ");
        double R = sc.nextDouble();
        System.out.print("Enter the Height of Cylinder: ");
        double H = sc.nextDouble();

        double V = 3.14*R*R*H;
        System.out.println("The Vol of the Cylinder is: "+V);
    }
}
