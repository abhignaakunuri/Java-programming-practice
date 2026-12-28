import java.io.File;
public class Main{
    public static void main(String[] args){
        try {
            File f = new File("Give a path name");//give your path name here
            System.out.println("File exists?"+f.exists());
            System.out.println("File created:"+f.createNewFile());
        }catch(Exception e){
            System.out.println("Get msg:"+e.getMessage());
        }
    }
}
