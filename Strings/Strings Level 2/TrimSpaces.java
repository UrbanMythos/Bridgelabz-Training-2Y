import java.util.*;
class TrimSpaces {
  static String myTrim(String s){
    int st=0,en=s.length()-1;
    while(st<=en&&s.charAt(st)==' ') st++;
    while(en>=st&&s.charAt(en)==' ') en--;
    String r="";for(int i=st;i<=en;i++) r+=s.charAt(i);
    return r;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    String a=myTrim(s),b=s.trim();
    System.out.println("Equal: "+a.equals(b));
  }
}
