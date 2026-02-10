class Solution{
    public static int longestSubarray(int arr[] , int k){
        int maxLen = 0;
        for(int i = 0 ;i < arr.length ; i++){
           int sum = 0;
           for(int j = i ; j < arr.length ; j++){
              sum += arr[j];
              if(sum == k){
                maxLen = Math.max(maxLen , j-i+1);
              }
           }
        }
        return maxLen;
       
    }
    public static void main(String[] args){
        int arr[] = {-3, 2, 1};
        int k = 6;
        int m = longestSubarray(arr, k);
        System.out.println(m);
    }
}

