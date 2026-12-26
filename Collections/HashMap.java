import java.util.*;

public class Main{
    public static void main(String[] args){
        Map<String,Integer> nums=new HashMap<>();
        nums.put("Abhi",23);
        nums.put("Abhay",34);
        nums.put("Anju",47);
        nums.put("Yogesh",26);
        for(String name:nums.keySet()){
            System.out.println(name+":"+nums.get(name));
        }
    }
}
