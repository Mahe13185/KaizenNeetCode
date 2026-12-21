class Solution {
    public boolean isAnagram(String s, String t) {
        // if(s.length() != t.length()) return false;

        // char[] s1 = s.toCharArray();
        // char[] s2 = t.toCharArray();

        // Arrays.sort(s1);
        // Arrays.sort(s2);

        // return Arrays.equals(s1,s2);
        

        HashMap<Character,Integer> map = new HashMap<>();
        for(char ele : s.toCharArray()){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        for(char ele : t.toCharArray()){
            map.put(ele,map.getOrDefault(ele,0)-1);
        }

        for(int value : map.values()){
            if(value != 0)
                return false;
        }
        return true;
    }
}
