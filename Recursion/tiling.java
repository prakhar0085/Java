public class tiling {
    public static int tilingProblem(int n){ // 2 X n (floor size)
        // base case
        if(n == 0 || n == 1){
            return 1;
        }

        // kam
        // vertical
        int fnm1 = tilingProblem(n-1);

        // horizonal
        int fnm2 = tilingProblem(n-2); 

        int totWays = fnm1 + fnm2;

        return totWays;



        // shortcut code
        // return tilingProblem(n-1) + tilingProblem(n-2);

    } 
    public static void main(String[] args){
        System.out.println(tilingProblem(4));

    }
    
}
