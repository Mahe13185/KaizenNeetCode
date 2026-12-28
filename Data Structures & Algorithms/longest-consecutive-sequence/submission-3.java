class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        if (nums.length == 0) return 0;
        for(int ele : nums)
            set.add(ele);
        
        int largest = 1;

        for(int ele : set){
            if(!set.contains(ele-1)){
                int count = 1;
                while(set.contains(ele + 1)){
                    count++;
                    ele++;
                }
                if(count > largest)
                    largest = count;
            }
        }
        return largest;
    }
}
