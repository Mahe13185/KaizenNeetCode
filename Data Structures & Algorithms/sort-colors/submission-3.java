class Solution {
    public void sortColors(int[] arr) {
        int n = arr.length;
        int low = 0;
        int current = 0;
        int high = n - 1;

        while(current <= high){
            if(arr[current] == 0){
                int temp = arr[low];
                arr[low] = arr[current];
                arr[current] = temp;
                current++;
                low++;
            }else if(arr[current] == 2){
                int temp = arr[current];
                arr[current] = arr[high];
                arr[high] = temp;
                high--;
            }else{
                current++;
            }
        }



        // int counter0 = 0 , counter1 = 0;
        // for(int ele : nums){
        //     if(ele == 0) counter0++;
        //     else if( ele == 1) counter1++;
        // }
        // for(int i=0;i<counter0;i++){
        //     nums[i] = 0;
        // }
        // for(int i=counter0; i<counter0+counter1;i++){
        //     nums[i] = 1;
        // }
        // for(int i=counter1+counter0;i<nums.length;i++){
        //     nums[i] = 2;
        // }
    }
}