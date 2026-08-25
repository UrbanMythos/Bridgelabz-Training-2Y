import java.util.*;
class ShortLong {
  static String[] mySplit(String s){
    ArrayList<String> list=new ArrayList<>();
    String w="";
    for(int i=0;i<s.length();i++){
      char c=s.charAt(i);
      if(c==' '){if(!w.isEmpty()){list.add(w);w="";}}
      else w+=c;
    }
    if(!w.isEmpty()) list.add(w);
    return list.toArray(new String[0]);
  }
  static int myLen(String s){
    int c=0;try{for(;;){s.charAt(c);c++;}}catch(Exception e){}
    return c;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String[] arr=mySplit(sc.nextLine());
    String min=arr[0],max=arr[0];
    for(String w:arr){
      if(myLen(w)<myLen(min)) min=w;
      if(myLen(w)>myLen(max)) max=w;
    }
    System.out.println("Shortest: "+min);
    System.out.println("Longest: "+max);
  }
}
