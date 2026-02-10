public class xxxxx {
    


public  static boolean containsDuplicate(int nums[] , int curridx , int compareidx) {
    if(curridx == nums.length){
     return false;
    }
    if(compareidx == nums.length){
     return containsDuplicate(nums , curridx+1 , compareidx + 2);
    }

    if(nums[curridx] == nums[compareidx]){
     return true;
    }

    return containsDuplicate(nums , curridx , compareidx+1);
    
     
 }
 public static void main(String[] args){
     int nums[] = { 1 ,2 , 3 };
     System.out.println(containsDuplicate(nums , 0 , 1));

 }
}
