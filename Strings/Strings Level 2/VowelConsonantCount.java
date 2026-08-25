import java.util.*;
class VowelConsonantCount {
  static boolean isVowel(char c){
    c=(c>='A'&&c<='Z')?(char)(c+32):c;
    return "aeiou".indexOf(c)>=0;
  }
  static int[] count(String s){
    int v=0,c=0;
    for(int i=0;i<s.length();i++){
      char ch=s.charAt(i);
      if(Character.isLetter(ch)){
        if(isVowel(ch)) v++; else c++;
      }
    }
    return new int[]{v,c};
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int[] res=count(sc.nextLine());
    System.out.println("Vowels: "+res[0]+" Consonants: "+res[1]);
  }
}
