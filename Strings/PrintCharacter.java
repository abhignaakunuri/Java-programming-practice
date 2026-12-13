class Characters{
    public void rug(String str){
       for(int i=0;i<str.length();i++){
           System.out.println(str.charAt(i));
       }
    }
}
public class Main{
    public static void main(String[] args){
        Characters c=new  Characters();
        String s="Hello";
        c.rug(s);
    }
}
