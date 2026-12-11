lass PositiveNegative{
    public int[] Posneg(int arr[]){
        int pos=0;
        int neg=0;
        int z=0;
        for(int i=0;i<arr.length;i++){
           if(arr[i]>0){
               pos+=1;
           }else if(arr[i]<0){
               neg+=1;
           }
           else{
               z+=1;
           }
        }
        return new int[]{pos,neg,z};

    }
}
public class Main{
    public static void main(String[] args){
        int arr[]={1,2,3,4};
        PositiveNegative l=new PositiveNegative();
        int[] result=l.Posneg(arr);
        System.out.println(result[0]+","+result[1]+","+result[2]);
    }
}
