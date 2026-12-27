import java.time.LocalDateTime;

public class Main{
    public static void main(String[] args){
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Date:"+" "+now);
        int hour = now.getHour();
        java.sql.Date sdate=new java.sql.Date(hour);
        System.out.println("SQL Date"+" "+sdate);
    }
}
