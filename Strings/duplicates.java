
//     public static void removeduplicates(String str , int idx){
//         StringBuilder newstr = new StringBuilder("");
//         boolean map[] = new boolean[26];
//         while(idx < str.length()){
//             char curr = str.charAt(idx);
//             if(map[curr - 'a'] == true){
//                 idx++;

//             }
//             else{
//                 map[curr-'a'] = true;
//                 newstr.append(curr);
//                 idx++;

//             }
//         }

//         System.out.println(newstr);


//     }

//     public static void main(String[] args) {
//         String str = "aappannacollege";
//         removeduplicates(str , 0);

//     }
// }


// 2 Method
class duplicates{
    public static void main(String[] args) {
        String str = "aappnacollege";
        String res = "";
        for(int i = 0 ; i < str.length() ; i++){
            String ch = "" + str.charAt(i);
            if(res.contains(ch)){
                continue;
            }
            res += ch;
        }
        System.out.println(res);


        
    }
}
