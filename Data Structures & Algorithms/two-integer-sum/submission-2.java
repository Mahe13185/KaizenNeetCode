class Solution {
    public int[] twoSum(int[] arr, int target) {
        int n = arr.length;
        HashMap<Integer,Integer> seen = new HashMap<>();
        for(int i=0;i<n;i++){
            int required = target - arr[i];
            if(seen.containsKey(required)){
                return new int[]{seen.get(required),i};
            }
            seen.put(arr[i],i);
        }
        return new int[]{-1,-1};
    }
}
