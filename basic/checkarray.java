// check our array is sorted or not 

public class checkarray{
    public static boolean printInc(int arr[]){
        int n = arr.length;
        for(int i = 0 ; i <= n-1 ; i++){
            if(arr[i] > arr[i+1]){
                return false;
            }

        }
        return true;






    }
    public static void main(String[] args) {
        int arr[] = {1 , 3 , 5, 6};
        System.out.println(printInc(arr));



    }
}
