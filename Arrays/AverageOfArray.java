class AverageArr{
    public float Average(int arr[]){
        float avg=0;
        float sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            avg=sum/arr.length;
        }
        return avg;
    }
}
public class Main{
    public static void main(String[] args){
        int arr[]={1,2,3,4};
        AverageArr r=new AverageArr();
        float result=r.Average(arr);
        System.out.println(result);
    }
}
