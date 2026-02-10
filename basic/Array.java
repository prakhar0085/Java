

// public class Array{
//     public static void main(String[] args) {
//         int marks[] = new int[100];
//         Scanner sc = new Scanner(System.in);
//         marks[0] = sc.nextInt();     // phy
//         marks[1] = sc.nextInt();     //maths 
//         marks[2] = sc.nextInt();     // chem
//         System.out.println("phy : " + marks[0]);
//         System.out.println("math : " + marks[1]);
//         System.out.println("chem: " + marks[2]);

//         marks[2] = 0;  // updation
//         System.err.println("chem :" + marks[2]);

//         int percentage = (marks[0] + marks[1] + marks[2])/3;
//         System.out.println("percentage = " + percentage + "%");

//         System.out.println("lenght of array = " + marks.length);
        
        
//     }
    
// }
        
    




// passing array as argument
// public class Array{

//     public static void update(int marks[] , int nonChangable)
//     {
//         nonChangable = 10;   


//         for(int i = 0 ; i < marks.length ; i++){
//             marks[i] = marks[i] + 1; 

//         }
//     }
//     public static void main(String[] args) {
//         int marks[] = {87 , 84 , 26};

//         int nonChangable = 5;
//         update(marks , nonChangable);  marks---> pass by Ref , nonchnageanble--> pass by value
//         System.out.println(nonChangable);

//         // print our marks
//         for(int i = 0 ; i < marks.length ; i++){
//             System.out.print(marks[i] + " ");
//         }
//         System.out.println();
        
//     }
// }



// Linear search
// public class Array{

//     public static int linearSearch(int number[] , int key) {
//         for(int i = 0 ; i < number.length ; i++){
//             if(number[i] == key){ 
//                 return i;
//             }
//         } 
//         return -1;

        
//     }
//     public static void main(String[] args) {
//         int number[] = {2 , 4 , 6 , 8 , 10 , 12 , 14 , 16};
//         int key = 10;

//        int index = linearSearch(number, key);
//        if(index == -1){
//         System.out.println("Not found");
//        }
//        else{
//         System.out.println("key is at index " + index);
//        }
//     }
//}

// RECURSION CODE for Linear Search
// public class array {
//     public static int linarSearch(int arr[] , int key , int index){
//         //base case
//         if(index >= arr.length){
//             return -1;
//         }
//         // kaam
//         if(arr[index] == key) {
//             return index;
//         }
//         return linarSearch(arr , key , index+1);

//     }
//     public static void main(String[] args) {
//         int arr[] = {2 , 6 , 3 , 7 , 8};
//         int key = 9;



//         System.out.println("our key is at index = " + linarSearch(arr,key , 0));
//     }
// }


// Largest number

// public class Array{

//     public static int getLargest(int number[]){
//         int largest = Integer.MIN_VALUE; // - INFINITY
//         int smallest = Integer.MAX_VALUE;  // + INFINITY
//         for(int i = 0 ; i < number.length ; i++){
//             if(largest < number[i]){
//                 largest = number[i];
//             }
//             if(smallest > number[i]){
//                 smallest = number[i];
//             }
//         }
//         System.out.println("smallest number is :" + smallest);
//         return largest;
//     }
//     public static void main(String[] args) {
//         int number[] = {1 , 2 , 6 , 3 , 5};
        
//         System.out.println("Largest number:" + getLargest(number));
        
        
//     }
// }









// Binary Search 

// public class Array{

//     public static int binarySearch(int number[] , int key){
//         int start = 0 , end = number.length - 1;
//         while(start <= end){
//             int mid = (start + end) / 2;

//             // comparisons
//             if(number[mid] == key){
//                 return mid;
//             }
//             if(number[mid] < key){  //right
//                 start = mid + 1;
//             }
//             else{     // left
//                 end = mid - 1;
//             }
//         }
//         return -1;

//     }
//     public static void main(String[] args) {
//         int number[] = {2 , 4 , 6 , 8 , 10 , 12 , 14};
//         int key = 8;
//         System.out.println("index for key is :" + binarySearch(number, key));

        
//     }
// }





// Reverse an array 
// public class Array {

//     public static void reverse(int number[]){
//         int first = 0 , last = number.length-1;
//         while(first < last){
//             // swap
//             int temp = number[last];
//             number[last] = number[first];
//             number[first] = temp;
//             first++;
//             last--;
//         }

//     }




//     public static void main(String[] args) {
//         int number[] = {2 , 4 , 6 , 8 , 10};
//         reverse(number);
//         for(int i = 0 ; i < number.length ; i++){
//             System.out.print(number[i] + " ");
//         }



// 2 method [REVERSE LOOP]
     //  for(int i = number.lenght - 1 ; i >= 0 ; i--){
    //    System.out.println(number[i]);
    // }


//         System.out.println();
//     }
// }



// Pairs in an array
// public class Array{

//     public static void printPairs(int number[]){
//         // total pairs
//         int tp = 0;
//         for(int i = 0 ; i<number.length ; i++){
//             int curr = number[i];  // 2 , 4 , 6 , 8 , 10 
//             for(int j = i+1 ; j < number.length ; j++){
//                 System.out.print("(" + curr + "," + number[j] + ")");
//                 tp++;
//             } 
//             System.out.println();     
//         }
//         System.out.println("total pairs: " + tp);
//     }
//     public static void main(String[] args) {
//         int number[] = {2 , 4 , 6 , 8, 10};
//         printPairs(number);
        
//     }
// }




//  Print Subarray
// public class Array {

//     public static void printSubarray(int number[]){
//         int ts = 0;
//         for(int i = 0 ; i < number.length ; i++){
//             int start = i;
//             for(int j = i ; j < number.length ; j++){
//                 int end = j;
//                 for(int k = start ; k <= end ; k++){      // print
//                     System.out.print(number[k] + " ");   //subarray
//                 }
//                 ts++;
//                 System.out.println();
//             }
//             System.out.println();
//         }
//         System.out.println("Total subarray:" + ts);
//     }

//     public static void main(String[] args) {
//         int number[] = {2 , 4 , 6 , 8 , 10};
//         // int number[] = {-1 , -2 , -4 , -8 , -10};

//         printSubarray(number);
//     }
// }




// max subarray sum 

// public  class Array {

//         public static void maxSubarray(int number[]){
//             int currSum = 0;
//             int maxSum  = Integer.MIN_VALUE;

//             for(int i = 0 ; i < number.length ; i++){
//                 int start = i;
//                 for(int j = i ; j < number.length ; j++){
//                     int end = j;
//                     currSum = 0;
//                     for(int k = start ; k <= end ; k++){      // print
//                           //subarray sum
//                         currSum += number[k];
//                     }
                  
//                     System.out.println(currSum);
//                     if(maxSum < currSum){
//                         maxSum = currSum;
//                     }
//                 }
                
//             }
//             System.out.println("max sum :" + maxSum);
//         }
    
//         public static void main(String[] args) {
//             int number[] = {2 , 4 , 6 , 8 , 10};
          
//             maxSubarray(number);
//         }
//     }
    
    

// 2nd method(Prefix sum)

// public  class Array {

//             public static void maxSubarray(int number[]){
//                 int currSum = 0;
//                 int maxSum  = Integer.MIN_VALUE;
//                 int prefix[] = new int[number.length];
//                 prefix[0] = number[0];
//                 //calculate prefix array
//                 for(int i = 1 ; i<prefix.length ; i++){
//                     prefix[i] = prefix[i-1] + number[i];
//                 }
    
//                 for(int i = 0 ; i < number.length ; i++){
//                     int start = i;
//                      for(int j = i ; j < number.length ; j++){
//                         int end = j;

//                         currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];
                        
                      
                        
//                         if(maxSum < currSum){
//                             maxSum = currSum;
//                         }
//                     }
                    
//                 }
//                 System.out.println("max sum :" + maxSum);
//             }
        
//             public static void main(String[] args) {
//                 int number[] = {1 , -2 , 6 , -1 , 3};
//                 maxSubarray(number);
//             }
//         }


// public class Array {

//     public static void maxSubarray(int[] number) {
//         int n = number.length;
//         long[] prefix = new long[n + 1]; // prefix[0] = 0 by default

//         // Step 1: Build prefix sum array
//         for (int i = 0; i < n; i++) {
//             prefix[i + 1] = prefix[i] + number[i];
//         }

//         long maxSum = Long.MIN_VALUE;

//         // Step 2: Check all subarrays using prefix sums
//         for (int start = 0; start < n; start++) {
//             for (int end = start; end < n; end++) {
//                 // Subarray sum = prefix[end + 1] - prefix[start]
//                 long currSum = prefix[end + 1] - prefix[start];

//                 if (currSum > maxSum) {
//                     maxSum = currSum;
//                 }
//             }
//         }

//         System.out.println("Max subarray sum: " + maxSum);
//     }

//     public static void main(String[] args) {
//         int[] number = {1, -2, 6, -1, 3};
//         maxSubarray(number);
//     }
// }





// 3rd Approach [KADANE'S ALGORITHM]

// public  class Array {

//             public static void kadanes(int number[]){
//                 int ms = Integer.MIN_VALUE;
//                 int cs = 0;

//                 for(int i = 0 ; i<number.length ; i++){
//                     cs = cs + number[i];
//                     if(cs < 0){
//                         cs = 0;
//                     }
//                     ms = Math.max(cs , ms);

//                 }
//                 System.out.println("our max subarray sum is :" + ms);

//             }
        
//             public static void main(String[] args) {
//                 int number[] = {-2 , -3 , 4 , -1 , -2 , 1 , 5 , -3};
//                 // int number[] = {-2 , -3 , -4 , -1 , -2 , -1 , -5 , -3};    // if all array element is 0
//                 kadanes(number);
//             }
//         }



// if all array element is Negative 
// class Array {
    
//     public static void kadans(int number[]){
//         int ms = Integer.MIN_VALUE;
        
//         for(int i = 0 ; i < number.length ; i++){
//             if(number[i] < 0){
//                 ms = Math.max(number[i] , ms);
//             }
//         }
//         System.out.println("our sum is:" + ms);
//     }
//     public static void main(String[] args) {
//         int number[] = {-1 , -2 , -4 , -8 , -10};
//         kadans(number);
       
//     }
// }


// Advanced version of  [KADANE'S ALGORITHM] that will handle ----->  (all poistive , all negative value , mix values)
// class Solution {
//     public int maxSubArray(int[] nums) {
//         int maxsum = nums[0]; // initialize with first element
//         int cs = nums[0];     // start with first element

//         for (int i = 1; i < nums.length; i++) {
//             cs = Math.max(nums[i], cs + nums[i]); // choose between starting new or continuing
//             maxsum = Math.max(maxsum, cs);        // update global max
//         }

//         return maxsum;
//     }
// }


// if we have to print that array also then 
// class Solution {
//     public int maxSubArray(int[] nums) {
//         int maxsum = nums[0];
//         int cs = nums[0];
        
//         int start = 0;
//         int end = 0;
//         int tempStart = 0;
        
//         for (int i = 1; i < nums.length; i++) {
//             // If current sum becomes negative, start fresh
//             if (cs < 0) {
//                 cs = nums[i];
//                 tempStart = i;
//             } else {
//                 cs = cs + nums[i];
//             }
            
//             // Update max and indices
//             if (cs > maxsum) {
//                 maxsum = cs;
//                 start = tempStart;
//                 end = i;
//             }
//         }
        
//         // Print subarray
//         System.out.print("Subarray: ");
//         for (int i = start; i <= end; i++) {
//             System.out.print(nums[i] + " ");
//         }
//         System.out.println();
        
//         return maxsum;
//     }
// }
// ```

// ## Key Idea

// **Simple rule:** If current sum goes negative, **abandon it** and start fresh from current element.

// ## Example

// Array: `[-2, 1, -3, 4, -1, 2, 1, -5, 4]`
// ```
// i=1: cs=1, start fresh at index 1
// i=2: cs=-2, continue
// i=3: cs<0, start fresh at index 3
// i=4: cs=3, continue
// i=5: cs=5, continue → update max
// i=6: cs=6, continue → update max (best: [4,-1,2,1])
// i=7: cs=1, continue
// i=8: cs=5, continue 
        




// Trappped Water Problem

// class Array{
//     public static int trappedRainwater(int height[]) {
//         //calculate left max boundary - aray
//         int n = height.length;
//         int leftMax[] = new int[n];
//         leftMax[0] = height[0];
//         for(int i = 1 ; i<n ; i++){
//             leftMax[i] = Math.max(height[i] , leftMax[i-1]);
//         }

//         //calculate right max boumndary - array
//         int rightMax[] = new int [n];
//         rightMax[n-1] = height[n-1];
//         for(int i = n-2 ; i>=0 ; i--){
//             rightMax[i] = Math.max(height[i] , rightMax[i+1]);
//         }



//         int trappedWater = 0;
//         //loop
//         for(int i = 0; i<n ; i++){
//             //waterLevel = min(leftmax bound , rightMax bound)
//             int waterLevel = Math.min(leftMax[i] , rightMax[i]);

//             //trapped water = waterlevel - height[i]
//             trappedWater += waterLevel - height[i];
//         }

//         return trappedWater;


        
//     }

// short code -----> [Two pointer approach]
// public static int trapp(int[] height) {
//     int n = height.length; 
//     int res = 0, l = 0, r = n - 1; 
//     int rMax = height[r]; 
//     int lMax = height[l]; 
//     while (l < r) { 
//         if (lMax < rMax) 
//         { 
//             l++; 
//             lMax = Math.max(lMax, height[l]); 
//             res += lMax - height[l]; 
//         } 
//         else { 
//             r--; 
//             rMax = Math.max(rMax, height[r]); 
//             res += rMax - height[r]; 
//         } 
//     } 
//     return res;
// }


//     public static void main(String[] args) {
//         int height[] = {4 , 2 , 0 , 6 , 3 , 2 , 5};
//         System.out.println(trappedRainwater(height));

//     }
// }




//Buy and sell stocks
// public class Array {

//     public static int buyAndSellStock(int price[]) {
//         int buyPrice = Integer.MAX_VALUE;
//         int maxProfit = 0;

//         for(int i = 0; i<price.length; i++){
//             if(buyPrice < price[i]){   //profit
//                 int profit = price[i] - buyPrice;  //today's profit
//                 maxProfit = Math.max(maxProfit , profit);
//             }else{
//                 buyPrice = price[i];
//             }
//         }
//         return maxProfit;
        
//     }
//     public static void main(String[] args) {
//         int price[] = {7 , 1 , 5 , 3 , 6 , 6 , 4};
//         System.out.println(buyAndSellStock(price));
        
//     }
// }
        


