class LargerstElement{
    public int Largest(int arr[]){
        int a=0;
        for(int i=0;i<arr.length;i++) {
            if (a < arr[i]) {
                a = arr[i];
            }
        }
            return a;
    }
}
public class Main{
    public static void main(String[] args){
        int arr[]={1,2,3,4};
        LargerstElement l=new LargerstElement();
        int result=l.Largest(arr);
        System.out.println(result);
    }
}
