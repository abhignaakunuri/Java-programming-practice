class Calculator{
    public int add(int a,int b){
        return a+b;
    }
    public int add(int a , int b,int c){
        return a+b+c;
    }
}
public class Main{
    public static void main(String[] args){
        Calculator cal=new Calculator();
        int n1=2;
        int n2=5;
        int n3=6;
        int result=cal.add(n1,n2);
        int result1=cal.add(n1,n2,n3);
        System.out.println(result+","+result1);

    }
}
