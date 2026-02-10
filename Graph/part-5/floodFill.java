public class floodFill {
    public void helper(int[][] image, int sr, int sc, int color, boolean[][] vis, int orgCol) {
        if(sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length
            || vis[sr][sc] || image[sr][sc] != orgCol) {
            return;
        }
        
        // Mark as visited and change color
        vis[sr][sc] = true;
        image[sr][sc] = color;
        
        //left
        helper(image, sr, sc-1, color, vis, orgCol);
        //right
        helper(image, sr, sc+1, color, vis, orgCol);
        //up
        helper(image, sr-1, sc, color, vis, orgCol);
        //down
        helper(image, sr+1, sc, color, vis, orgCol);
    }
    
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        boolean[][] vis = new boolean[image.length][image[0].length];
        helper(image, sr, sc, color, vis, image[sr][sc]);
        return image;
    }
    
    public static void main(String[] args) {
        floodFill obj = new floodFill();
        
        // Example test case
        int[][] image = {
            {1, 1, 1},
            {1, 1, 0},
            {1, 0, 1}
        };
        
        int sr = 1, sc = 1, newColor = 2;
        
        System.out.println("Original Image:");
        printImage(image);
        
        int[][] result = obj.floodFill(image, sr, sc, newColor);
        
        System.out.println("\nAfter Flood Fill:");
        printImage(result);
    }
    
    public static void printImage(int[][] image) {
        for(int i = 0; i < image.length; i++) {
            for(int j = 0; j < image[0].length; j++) {
                System.out.print(image[i][j] + " ");
            }
            System.out.println();
        }
    }
}
