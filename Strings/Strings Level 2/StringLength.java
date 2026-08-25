import java.util.*;
class StringLength {
  static int myLen(String s){
    int c=0;
    try{for(;;){s.charAt(c);c++;}}
    catch(Exception e){}
    return c;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.next();
    System.out.println("MyLen: "+myLen(s));
    System.out.println("Built-in: "+s.length());
  }
}
