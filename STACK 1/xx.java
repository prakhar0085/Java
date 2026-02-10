import java.util.*;

public class xx {
    
    /**
     * Calculates trapped rainwater using stack approach
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static int trap(int[] height) {
        if (height == null || height.length <= 2) {
            return 0;
        }
        
        Stack<Integer> stack = new Stack<>();
        int water = 0;
        
        for (int i = 0; i < height.length; i++) {
            // While stack is not empty and current height is greater than 
            // height at stack top index
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int bottom = stack.pop(); // This will be the bottom of water pool
                
                if (stack.isEmpty()) {
                    break; // No left boundary
                }
                
                int left = stack.peek(); // Left boundary
                int right = i; // Right boundary (current index)
                
                // Calculate trapped water for this segment
                int width = right - left - 1;
                int waterHeight = Math.min(height[left], height[right]) - height[bottom];
                water += width * waterHeight;
            }
            
            stack.push(i); // Push current index to stack
        }
        
        return water;
    }
    
    /**
     * Alternative two-pointer approach for comparison
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static int trapTwoPointers(int[] height) {
        if (height == null || height.length <= 2) {
            return 0;
        }
        
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;
        
        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }
        
        return water;
    }
    
    // Helper method to visualize the elevation map
    public static void printElevationMap(int[] height) {
        int maxHeight = Arrays.stream(height).max().orElse(0);
        
        System.out.println("Elevation Map:");
        for (int level = maxHeight; level > 0; level--) {
            for (int i = 0; i < height.length; i++) {
                if (height[i] >= level) {
                    System.out.print("█ ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        
        // Print indices
        for (int i = 0; i < height.length; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        // Test cases
        int[][] testCases = {
            {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1},
            {3, 0, 2, 0, 4},
            {4, 2, 0, 3, 2, 5},
            {1, 2, 3, 4, 5}, // No water can be trapped
            {5, 4, 3, 2, 1}  // No water can be trapped
        };
        
        for (int i = 0; i < testCases.length; i++) {
            int[] height = testCases[i];
            System.out.println("\n=== Test Case " + (i + 1) + " ===");
            System.out.println("Input: " + Arrays.toString(height));
            
            printElevationMap(height);
            
            int stackResult = trap(height);
            int twoPointerResult = trapTwoPointers(height);
            
            System.out.println("Trapped water (Stack): " + stackResult);
            System.out.println("Trapped water (Two Pointers): " + twoPointerResult);
            
            // Verify both methods give same result
            assert stackResult == twoPointerResult : "Results don't match!";
        }
        
        System.out.println("\nAll test cases passed!");
    }
}
