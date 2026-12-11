class ArraySum{
    public int sumarr(int arr[]){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        return sum;
        }
        }

        public class Main {
            public static void main(String[] args) {
                ArraySum s = new ArraySum();
                int arr[] = {1, 2, 3, 4};
                int result = s.sumarr(arr);
                System.out.println(result);
            }

        }
