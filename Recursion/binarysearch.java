

public class binarysearch {
    public static int  binarySearch(int arr[] , int start , int end , int key){
        //base case
        if(start < 0){
            return -1;

        }

        while(start <= end){
            int mid = start + (end - start)/2;
            if(arr[mid] == key){
                return mid;
            }else if(arr[mid] < key){
                // traverse towards right side of an array
                return binarySearch(arr, mid+1, end, key);
            }else{
                //traverse towards left side of an array
                return binarySearch(arr, start, mid-1, key);
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int arr[] = { 2  ,8 ,14 , 15 , 18 , 19};
        int start = 0;
        int end = arr.length-1;
        int key = 14;
        // int result = binarySearch(arr, start, end, key);
        // System.out.println("key is index = " + result);
        System.out.println("key is index = " + binarySearch(arr, start, end, key));


    }
    
}
