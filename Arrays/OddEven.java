class OddEven{
    public int[] count(int arr[]){
        int odd=0;
        int even=0;
        for(int i=0;i<arr.length;i++) {
            if(arr[i]%2==0){
                even+=1;
            }
            else{
                odd+=1;
            }
        }
        return new int[]{odd,even};
    }
}
public class Main{
    public static void main(String[] args){
        int arr[]={1,2,3,4};
        OddEven l=new OddEven();
        int[] result=l.count(arr);
        System.out.println(result[0]+","+result[1]);
    }
}
