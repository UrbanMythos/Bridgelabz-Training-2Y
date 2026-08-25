import java.util.*;
class CompareStrings {
  static boolean compare(String a, String b){
    if(a.length()!=b.length()) return false;
    for(int i=0;i<a.length();i++)
      if(a.charAt(i)!=b.charAt(i)) return false;
    return true;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s1=sc.next(),s2=sc.next();
    boolean res=compare(s1,s2);
    System.out.println("charAt compare: "+res);
    System.out.println("equals compare: "+s1.equals(s2));
  }
}
