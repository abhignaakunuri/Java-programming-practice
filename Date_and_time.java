
public class Main{
    public static void main(String[] args){
        java.util.Date date=new java.util.Date();
        System.out.println("Date:"+" "+date);
        long time=date.getTime();
        System.out.println("Time:"+" "+time);
        java.sql.Date sdate=new java.sql.Date(time);
        System.out.println("SQL Date"+" "+sdate);
    }
}
