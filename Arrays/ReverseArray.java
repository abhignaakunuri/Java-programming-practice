import java.util.Arrays;

class ReverseArray{
    public int[] reverse(int arr[]){
        int a[]=new int[arr.length];
        for(int i=arr.length-1;i>=0;i--) {
            a[arr.length - 1 - i] = arr[i];
        }
        return a;
    }
}
public class Main{
    public static void main(String[] args){
        int arr[]={1,2,3,4};
        int n1=2;
        ReverseArray l=new ReverseArray();
        int[] result=l.reverse(arr);
        System.out.println(Arrays.toString(result));
    }
}

