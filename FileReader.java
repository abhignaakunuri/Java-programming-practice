import java.io.*;
public class Main{
    public static void main(String[] args){
        String filepath = "C:\\Users\\abhig\\Downloads\\Abhi.txt";
        FileReader fileReader=null;
        try {
            File f = new File(filepath);
            fileReader=new FileReader(f);
            int i=fileReader.read();
            while(i!=-1){
                System.out.print(i+"->");
                System.out.println((char)i);
                i=fileReader.read();
            }
        }catch(Exception e){
            System.out.println("Get msg:"+e.getMessage());
        }finally{
            try {
                if (fileReader != null) {
                    fileReader.close();
                }
            }catch(IOException e){
                System.out.println("Get msg:"+e.getMessage());
            }
        }
    }
}
