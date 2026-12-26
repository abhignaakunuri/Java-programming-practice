import java.util.*;

public class Main{
    public static void main(String[] args){
        Set<Integer> nums=new TreeSet<Integer>();
        nums.add(2);
        nums.add(4);
        nums.add(3);
        nums.add(5);
        nums.add(5);
        Iterator<Integer> iterator=nums.iterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
