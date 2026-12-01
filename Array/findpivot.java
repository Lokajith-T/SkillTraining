import java.util.*;
class Solution {
    public int pivotIndex(int[] nums) {
        int sum = 0;
        for(int i=0;i<nums.length;i++){
            sum = sum + nums[i];
        }
        int mid = 0;
        int Right_sum = 0;
        for(int i=nums.length-1;i>=0;i--){
            sum -= nums[i];
            if(sum == Right_sum)
                return i; 
            Right_sum +=nums[i];           
        }  
        return -1;
}
}
