import java.io.*;
public class Main{
    public static void main(String[] args){
        String filepath = "Your File name";
        FileWriter writer=null;
        try {
            File f = new File(filepath);
            writer = new FileWriter(f,true);
            writer.write("Java");
            writer.write("\n");
            char[] ch={'a','e','i'};
            writer.write(ch);
            writer.write("\n");
        }catch(Exception e){
            System.out.println("Get msg:"+e.getMessage());
        }finally{
            try {
                if (writer != null) {
                    writer.close();
                }
            }catch(IOException e){
                System.out.println("Get msg:"+e.getMessage());
            }
        }
    }
}
