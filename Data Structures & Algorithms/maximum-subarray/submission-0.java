class Solution {
    public int maxSubArray(int[] nums) {
        int currSum = nums[0];
        int maxSum = nums[0];
        int n = nums.length;
        for(int i=1;i<n;i++){
            currSum = Math.max(nums[i],nums[i]+currSum);
            maxSum = Math.max(currSum,maxSum);
        }
        return maxSum;
    }
}
