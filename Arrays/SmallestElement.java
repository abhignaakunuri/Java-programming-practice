class SmallestElement{
    public int Smallest(int arr[]){
        int a= Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++) {
            if (a > arr[i]) {
                a = arr[i];
            }
        }
            return a;
    }
}
public class Main{
    public static void main(String[] args){
        int arr[]={1,2,3,4,3,5,4,5,2,3,6,2};
        SmallestElement l=new SmallestElement();
        int result=l.Smallest(arr);
        System.out.println(result);
    }
}
