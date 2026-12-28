class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        int n = nums.length;
        int largest = n / 3;


        for(int ele : nums)
            map.put(ele , map.getOrDefault(ele , 0) + 1);
        
        for(int key : map.keySet()){
            if(map.get(key) > largest)
                list.add(key);
        }
        return list;
    }
}