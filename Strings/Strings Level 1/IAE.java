import java.util.*;
class IAE {
  static void generate(String s){System.out.println(s.substring(3,1));}
  static void handle(String s){
    try{System.out.println(s.substring(3,1));}
    catch(Exception e){System.out.println("Handled: "+e);}
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.next();
    handle(s);
  }
}
