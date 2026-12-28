import java.io.File;
public class Main{
    public static void main(String[] args){
        try {
            File d = new File("C:\\Users\\abhig\\Downloads\\Abhi");
            System.out.println("File exists?"+d.exists());
            if(!d.exists()) {
                System.out.println("File created:" + d.mkdir());
            }
        }catch(Exception e){
            System.out.println("Get msg:"+e.getMessage());
        }
    }
}
