class Animal{
    public void show(){
        System.out.println("A");
    }
}
class Dog extends Animal{
    public void show(){
        System.out.println("B");
    }
}
public class Main{
    public static void main(String[] args){
        Animal a=new Animal();
        a.show();
        a=new Dog();
        a.show();
    }
}
