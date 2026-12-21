class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int highest = n/2;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele : nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
            if(map.get(ele) > highest)
                return ele;
        }
        return 0;
    }
}