
import java.util.ArrayList;

// Brute force approach -----> Tc --> O(n*2)



// public class containerwater {
//     public static int storeWater(ArrayList<Integer> height){
//         int maxWater = 0;
//         // brute force
//         for(int i = 0 ; i < height.size() ; i++){
//             for(int j = i+1 ; j < height.size() ; j++){
//                 int ht = Math.min(height.get(i) , height.get(j));
//                 int width = j-i;
//                 int currWater = ht * width;
//                 maxWater = Math.max(maxWater , currWater);
//             }
            
//         }
//         return maxWater;

//     }


//     public static void main(String[] args) {
//         ArrayList<Integer> heigth  = new ArrayList<>();
//         // 1 , 8 , 6 , 2 , 5, 4 , 8 , 3 , 7
//         heigth.add(1);
//         heigth.add(8);
//         heigth.add(6);
//         heigth.add(2);
//         heigth.add(5);
//         heigth.add(4);
//         heigth.add(8);
//         heigth.add(3);
//         heigth.add(7);

//         System.out.println(storeWater(heigth));
        
//     }
    
// }



// 2nd Approach
// 2 pointer approach
public class containerwater {
    public static int storeWater(ArrayList<Integer> height){
        int maxWater = 0;

        int lp = 0 ;
        int rp = height.size()-1;
        // 2 pointer approach
        while(lp < rp){
            int ht = Math.min(height.get(lp) , height.get(rp));
            int width = rp - lp;
            int currWater = ht * width;
            maxWater = Math.max(maxWater , currWater);


            // update
            if(height.get(lp) < height.get(rp)){
                lp++;

            }else{
                rp--;
            }
        }
       
         
        
        return maxWater;

    }


    public static void main(String[] args) {
        ArrayList<Integer> heigth  = new ArrayList<>();
        // 1 , 8 , 6 , 2 , 5, 4 , 8 , 3 , 7
        heigth.add(1);
        heigth.add(8);
        heigth.add(6);
        heigth.add(2);
        heigth.add(5);
        heigth.add(4);
        heigth.add(8);
        heigth.add(3);
        heigth.add(7);

        System.out.println(storeWater(heigth));
        
    }
    
}



