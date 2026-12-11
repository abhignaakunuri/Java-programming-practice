class MinimiseNum{
    public int reduce(int n){
        int r=0;
        while(n!=0){
            int digit=n%10;
            r=r+digit;
            n=n/10;
        }
        return r;
    }
}
public class Main{
    public static void main(String[] args){
        MinimiseNum r=new MinimiseNum();
        int n1=123;
        int result=r.reduce(n1);
        while(result>9){
            result=r.reduce(result);
        }
        System.out.println(result);
    }
}

