class Human{
    private int age;
    private String name;

    public Human(){
        age=12;
        name="Abhi";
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
        Human h = new Human();
        System.out.println(h.getAge()+ " " + h.getName());
    }
}
