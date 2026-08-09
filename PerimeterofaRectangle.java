import java.util.*;
public class PerimeterofaRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Length of the Rectangle: ");
        int L = sc.nextInt(); 
        System.out.print("Enter Width of the Rectangle: ");
        int W = sc.nextInt(); 
        
        int P = 2 * (L + W);
        System.out.println("The Perimeter of the Rectangle: "+P);
    }
}
