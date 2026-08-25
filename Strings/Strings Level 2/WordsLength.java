import java.util.*;
class WordsLength {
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
  static String[][] wordTable(String[] arr){
    String[][] res=new String[arr.length][2];
    for(int i=0;i<arr.length;i++){
      res[i][0]=arr[i];
      res[i][1]=String.valueOf(myLen(arr[i]));
    }
    return res;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    String[][] t=wordTable(mySplit(s));
    for(String[] r:t) System.out.println(r[0]+" "+Integer.parseInt(r[1]));
  }
}
