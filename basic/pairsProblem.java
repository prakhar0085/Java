// 2. Adjacent Pairs (Consecutive Elements)
// Two elements that are next to each other:
// javaint[] arr = {10, 20, 30, 40, 50};

// // Adjacent pairs:
// // (10, 20), (20, 30), (30, 40), (40, 50)

// for (int i = 0; i < arr.length - 1; i++) {
//     System.out.println("Pair: (" + arr[i] + ", " + arr[i+1] + ")");
// }


// 3. Pairs with a Specific Condition
// Often in programming problems, we look for pairs that satisfy certain conditions:
// Example: Pair with Given Sum
// Find two numbers that add up to a target:
// javaint[] arr = {2, 7, 11, 15};
// int target = 9;

// // Find pair that sums to 9
// // Answer: (2, 7) because 2 + 7 = 9

// public static void findPairWithSum(int[] arr, int target) {
//     for (int i = 0; i < arr.length; i++) {
//         for (int j = i + 1; j < arr.length; j++) {
//             if (arr[i] + arr[j] == target) {
//                 System.out.println("Pair: (" + arr[i] + ", " + arr[j] + ")");
//             }
//         }
//     }
// }


// 5. Common Pair Problems
// Problem 1: Count Pairs with Difference K
// java// arr = {1, 5, 3, 4, 2}, k = 2
// // Pairs with difference 2: (1,3), (3,5), (2,4)

// public static int countPairsWithDiff(int[] arr, int k) {
//     int count = 0;
//     for (int i = 0; i < arr.length; i++) {
//         for (int j = i + 1; j < arr.length; j++) {
//             if (Math.abs(arr[i] - arr[j]) == k) {
//                 count++;
//             }
//         }
//     }
//     return count;
// }



public class pairsProblem{

    public static void printPairs(int number[]){
        // total pairs
        int tp = 0;
        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i<number.length ; i++){
            int curr = number[i];  // 2 , 4 , 6 , 8 , 10 
            for(int j = i+1 ; j < number.length ; j++){
                System.out.print("(" + curr + "," + number[j] + ")");
                tp++;
                if(max < curr + number[j]){
                    max = curr + number[j];
                    
                }
            } 
            System.out.println();     
        }
        System.out.println("total pairs: " + tp);
        System.out.println( "max Pair sum is :" + max);
    }
    public static void main(String[] args) {
        int number[] = {2 , 4 , 6 , 8, 10};
        printPairs(number);
        
    }
}