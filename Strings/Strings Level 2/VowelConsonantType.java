import java.util.*;
class VowelConsonantType {
  static String type(char c){
    c=(c>='A'&&c<='Z')?(char)(c+32):c;
    if("aeiou".indexOf(c)>=0) return "Vowel";
    if(c>='a'&&c<='z') return "Consonant";
    return "Not a Letter";
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    for(int i=0;i<s.length();i++)
      System.out.println(s.charAt(i)+" "+type(s.charAt(i)));
  }
}
