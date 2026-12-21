class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[n-1];
        int i =0;
        int limit = Math.min(first.length(),last.length());
        while(i<limit && first.charAt(i) == last.charAt(i))
            i++;
        return first.substring(0,i);







        // Arrays.sort(strs);
        // char[] first = strs[0].toCharArray();
        // char[] last = strs[n-1].toCharArray();
        // StringBuilder sb = new StringBuilder();

        // for(int i=0;i<first.length;i++){
        //     if(first[i] != last[i])
        //         break;
        //     sb.append(first[i]);
        // }
        // return sb.toString();
        
    }
}