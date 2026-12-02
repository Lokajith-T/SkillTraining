class Solution {
    public int[] sortedSquares(int[] nums) {
       int[] sq=new int[nums.length];
       for(int i=0;i<nums.length;i++){
            sq[i] = nums[i]*nums[i];
       }
       int temp=0;
       for(int i=0;i<nums.length;i++){
        int min=i;
            for(int j=i+1;j<nums.length;j++){
                if(sq[j]<sq[min]){
                    min=j;
                }
            }
          temp=sq[i];
          sq[i]=sq[min];
          sq[min]=temp;  
            
       }
       return sq;
    }
}
