import java.util.*;
class Voting {
  static int[] ages(int n){
    int[] arr=new int[n];
    Random r=new Random();
    for(int i=0;i<n;i++) arr[i]=10+r.nextInt(90);
    return arr;
  }
  static String[][] canVote(int[] arr){
    String[][] res=new String[arr.length][2];
    for(int i=0;i<arr.length;i++){
      res[i][0]=String.valueOf(arr[i]);
      res[i][1]=arr[i]>=18?"true":"false";
    }
    return res;
  }
  public static void main(String[] args){
    int[] arr=ages(10);
    String[][] t=canVote(arr);
    for(String[] r:t) System.out.println(r[0]+" "+r[1]);
  }
}
