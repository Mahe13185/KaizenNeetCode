class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = names.length;
        Integer[] arr = new Integer[n];

        for(int i =0;i<n;i++){
            arr[i] = i;
        }

        Arrays.sort(arr , (a,b) -> Integer.compare(heights[b] , heights[a]));

        String[] res = new String[n];
        for(int i=0;i<n;i++){
            res[i] = names[arr[i]];
        }
        return res;





        // Map<Integer,String> map = new TreeMap<>( (a,b) -> Integer.compare(b,a));
        // int n = names.length;
        // for(int i=0;i<n;i++){
        //     map.put(heights[i],names[i]);
        // }

        // return map.values().toArray(new String[0]);
    }
}