class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] leftSum = new int[nums.length];
        int[] rightSum = new int[nums.length];
        int[] diff = new int[nums.length];
        int leftTotal =0;
        int rightTotal =0;
        for(int i=0;i<nums.length;i++){
            leftSum[i]=leftTotal;
            leftTotal += nums[i];
        }
        for(int i=nums.length-1;i>=0;i--){
            rightSum[i] = rightTotal;
            rightTotal +=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            diff[i]=Math.abs(leftSum[i] - rightSum[i]);
        }
        return diff;
    }
}
