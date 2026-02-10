

public class duplicates {
    public static void removeDuplicates(String str , int idx , StringBuilder newStr , boolean map[]){
         if(idx == str.length()){
            System.out.println(newStr);
            return;

         }

         //kaam
         char currChar = str.charAt(idx);
         if(map[currChar - 'a'] == true){
            //duplicates
            removeDuplicates(str, idx+1, newStr, map);
         }else{
            map[currChar -'a'] = true;
            removeDuplicates(str, idx+1, newStr.append(currChar), map);
         }
    }



   // Iterative method to remove the duplicates from the String

   public static String duplicates(String str){
      StringBuilder newstr = new StringBuilder("");
      boolean map[] = new boolean[26];
      int idx = 0;
     while(idx < str.length()){
         char currChar = str.charAt(idx);
         if(map[currChar - 'a'] == true){
            idx++;

         }
         else{
            map[currChar -  'a'] = true;
            idx++;
            newstr.append(currChar);
         }
      }
      return newstr.toString();
   }
    public static void main(String[] args) {
         String str = "appnnacollege";
         // removeDuplicates(str, 0, new StringBuilder(" "), new boolean[26]);
         System.out.println(duplicates(str));
        
    }
    
}
