class NPE {
  static void generate(){String t=null;System.out.println(t.length());}
  static void handle(){
    try{String t=null;System.out.println(t.length());}
    catch(Exception e){System.out.println("Handled: "+e);}
  }
  public static void main(String[] args){
    
    handle();
  }
}
