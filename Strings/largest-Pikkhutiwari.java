

public class largest {
    public static void main(String[] args) {
        String fruits[] = {"apple" , "mango" , "banana"};
        String largest = fruits[0];
        for(int i = 1 ; i<fruits.length; i++){   //for(int i = 1 ; i<fruits.length(); i++) we can not write like this as fruits[] is array type String
            if(largest.compareTo(fruits[i]) < 0){
                largest = fruits[i];

            }
        }
        System.out.println(largest);


        // String s1 = "pw";    //memory allocates in string constant poll which is inside in  heap area 
        // String s2 = "pw";

        // String s3 = new String("pwskills");   // memory allocates in heap area and outside string constant poll
        // String s4 = new String("pwskills");

        // System.out.println(s1 == s2);
        // System.out.println(s3 == s4);
    }
    
}









