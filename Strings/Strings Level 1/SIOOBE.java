import java.util.*;
class SIOOBE {
  static void generate(String s){System.out.println(s.charAt(s.length()));}
  static void handle(String s){
    try{System.out.println(s.charAt(s.length()));}
    catch(Exception e){System.out.println("Handled: "+e);}
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.next();
    handle(s);
  }
}
