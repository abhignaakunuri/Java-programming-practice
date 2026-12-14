class Human{
    private int age;
    private String name;

    public Human(int a,String n){
        age=a;
        name=n;
    }
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
}
public class Main {
    public static void main(String[] args) {
        Human h = new Human(21,"Abhi");
        Human h1 = new Human(24,"Abhay");
        System.out.println(h.getAge()+ " " + h.getName());
        System.out.println(h1.getAge()+ " " + h1.getName());
    }
}
