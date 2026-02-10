public class linearsearch {
    public static int linarSearch(int arr[] , int key , int index){
        //base case
        if(index >= arr.length){
            return -1;
        }
        // kaam
        if(arr[index] == key) {
            return index;
        }
        return linarSearch(arr , key , index+1);

    }
    public static void main(String[] args) {
        int arr[] = {2 , 6 , 3 , 7 , 8};
        int key = 9;



        System.out.println("our key is at index = " + linarSearch(arr,key , 0));
    }
}


// Best Case:
// The target element is found at the first position. In this case, the function terminates after one comparison.
// Time Complexity: 𝑂(1)


// Worst Case:
// The target element is not in the array, or it is found at the last position. The function will make 
// n recursive calls (one for each element of the array).
// Time Complexity: O(n).

// Average Case:
// On average, the target will be located in the middle of the array. Still, the linear nature of the search means we may have to check half the elements, on average.
// Time Complexity: O(n).

// Space Complexity:
// The recursive approach uses additional stack space due to the recursive calls:
// Each recursive call pushes a new frame onto the call stack.
// In the worst case, there are n recursive calls.Thus, 
// space complexity is : O(n) for the recursion stack.

// For comparison:

// Iterative linear search has O(1) space complexity since it does not use recursion.

