class Calc{
    public int add(int n1,int n2){
        return n1+n2;
    }
    public int sub(int n1,int n2){
        return n1-n2;
    }
}
class AdvCalc extends Calc{
    public int mul(int n1,int n2){
        return n1*n2;
    }
    public int div(int n1,int n2){
        return n1/n2;
    }
    public int add(int n1,int n2){
        return n1+n2;
    }
}
class AdvCalc1 extends AdvCalc{
    public int mod(int n1,int n2){
        return n1%n2;
    }

}
public class Main{
    public static void main(String[] args){
        AdvCalc1 c=new AdvCalc1();
        int a=6;
        int b=3;
        int add1=c.add(a,b);
        int sub1=c.sub(a,b);
        int mul1=c.mul(a,b);
        int div1=c.div(a,b);
        int mod=c.mod(a,b);
        System.out.println("add:"+add1+"\nsub:"+sub1+"\nmul:"+mul1+"\ndiv:"+div1+"\nmod:"+ mod);
    }
}
