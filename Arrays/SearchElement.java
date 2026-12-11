class SearchElement{
    public int search(int arr[],int n){
        for(int i=0;i<arr.length;i++) {
            if (arr[i] == n){
                return arr[i];
            }
        }
        return -1;

    }
}
public class Main{
    public static void main(String[] args){
        int arr[]={1,2,3,4};
        int n1=2;
        SearchElement l=new SearchElement();
        int result=l.search(arr,n1);
        System.out.println(result);
    }
}

