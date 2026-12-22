class Solution {
    public void rotateArr(int[] arr , int left, int right){
        while(left<right){
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
        }
    }
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        rotateArr(nums,0,nums.length - 1);
        rotateArr(nums,0,k-1);
        rotateArr(nums,k,nums.length - 1);
    }
}