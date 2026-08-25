import java.util.*;
class RPS {
  static String comp(){
    String[] c={"rock","paper","scissors"};
    return c[(int)(Math.random()*3)];
  }
  static int win(String u,String c){
    if(u.equals(c)) return 0;
    if(u.equals("rock")&&c.equals("scissors")) return 1;
    if(u.equals("scissors")&&c.equals("paper")) return 1;
    if(u.equals("paper")&&c.equals("rock")) return 1;
    return -1;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt(),pw=0,cw=0;
    for(int i=0;i<n;i++){
      String u=sc.next(),c=comp();
      int r=win(u,c);
      if(r==1) pw++; else if(r==-1) cw++;
      System.out.println("User:"+u+" Comp:"+c+" Result:"+r);
    }
    System.out.println("User wins:"+pw+" Comp wins:"+cw);
    System.out.println("User %:"+(pw*100.0/n)+" Comp %:"+(cw*100.0/n));
  }
}
