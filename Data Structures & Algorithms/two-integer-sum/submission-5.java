class Solution {
    public int[] twoSum(int[] arr, int target) {

        HashMap<Integer,Integer> seen = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int required = target - arr[i];
            if(seen.containsKey(required)){
                return new int[]{seen.get(required),i};
            }
            seen.put(arr[i],i);
        }
        return new int[]{-1,-1};
    }
}
