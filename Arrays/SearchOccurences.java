class SearchMatch{
    public int match(int[] arr,int n){
        int found=0;
        for(int i=0;i<arr.length;i++){
            if(n==arr[i]){
                found+=1;

            }
        }
        return found;
    }
}
public class Main{
    public static void main(String[] args){
        int[] arr={2,2,2,3,4,5};
        int n1=2;
        SearchMatch s=new SearchMatch();
        int result=s.match(arr,n1);
        System.out.println(result);
    }
}
