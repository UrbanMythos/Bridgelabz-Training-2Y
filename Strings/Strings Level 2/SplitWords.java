import java.util.*;
class SplitWords {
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
  static boolean compare(String[] a,String[] b){
    if(a.length!=b.length) return false;
    for(int i=0;i<a.length;i++) if(!a[i].equals(b[i])) return false;
    return true;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    String[] a=mySplit(s),b=s.split(" ");
    System.out.println("Equal: "+compare(a,b));
  }
}
