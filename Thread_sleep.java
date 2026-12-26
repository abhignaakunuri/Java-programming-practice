class A extends Thread{
    public void run(){
        for(int i=0;i<=100;i++){
            System.out.println("Hi");
try{
    Thread.sleep(1000);
}catch(InterruptedException e){
    System.out.println("Thread interrupted: " +e);
 }
        }
    }
}
public class Main{
    public static void main(String[] args){
        A a=new A();

        a.setPriority(Thread.MAX_PRIORITY);

        a.start();

    }
}
