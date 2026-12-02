class Solution {
    public int majorityElement(int[] nums) {
     Arrays.sort(nums);
     int highest=0;
     int highest_element=0;
     if(nums.length==1){
        return nums[0];
     }
     for(int i=0;i<nums.length;i++){
        int count =0;
        while(i+1<nums.length && nums[i]==nums[i+1]){
            count++;
            i++;
        }
        if(count>highest){
            highest=count;
            highest_element = nums[i];
        }
     }
     return highest_element;
    }
}
