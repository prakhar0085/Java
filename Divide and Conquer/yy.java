public class yy {

    // ques-1

    // public static void maxElement(int arr[]){
    //     int max = 0;
    //     int min = Integer.MAX_VALUE;
    //     for(int i = 0 ; i < arr.length ; i++){
    //         int curr = arr[i];
    //         max = Math.max(curr, max);
    //         min = Math.min(curr, min);
    //     }
    //     System.out.println("Max element = " + max);
    //     System.out.println("Min element = " + min);
    // }

    // ques-2

    // public static void reverse(int arr[]){
    //     int start = 0 , end = arr.length-1;
    //     while(start < end){
    //         int temp = arr[end];
    //         arr[end] = arr[start];
    //         arr[start] = temp;
    //         start++;
    //         end--;

    //     }
    // }

    // ques-4
    public static boolean duplicates(int arr[]){
        for(int i = 0 ; i < arr.length ; i++){
            int curr = arr[i];
            for(int j = i+1 ; j < arr.length ; j++){
                if(curr == arr[j]){
                    return true;
                }

            }
        }
        return false;
        

        
    }
   



    public static void main(String[] args) {
        int arr[] =  {1,2,3 , 1};
        System.out.println(duplicates(arr));
       
    }
    
}
