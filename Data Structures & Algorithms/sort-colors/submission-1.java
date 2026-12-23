class Solution {
    public void sortColors(int[] nums) {
        int counter0 = 0 , counter1 = 0, counter2 = 0;
        for(int ele : nums){
            if(ele == 0) counter0++;
            else if( ele == 1) counter1++;
            else counter2++;
        }
        for(int i=0;i<counter0;i++){
            nums[i] = 0;
        }
        for(int i=counter0; i<counter0+counter1;i++){
            nums[i] = 1;
        }
        for(int i=counter1+counter0;i<nums.length;i++){
            nums[i] = 2;
        }
    }
}