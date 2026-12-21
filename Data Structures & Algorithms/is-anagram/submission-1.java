class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        char[] s1 = s.toCharArray();
        char[] s2 = t.toCharArray();

        Arrays.sort(s1);
        Arrays.sort(s2);


        return Arrays.equals(s1,s2);
        // HashMap<Character,Integer> map = new HashMap<>();

        // for(char ch : s.toCharArray()){
        //     map.put(ch,map.getOrDefault(ch,0) + 1);
        // }

        // for(char ch : t.toCharArray()){
        //     map.put(ch,map.getOrDefault(ch,0) - 1);
        // }

        // for(int value : map.values()){
        //     if(value != 0)
        //         return false;
        // }
        // return true;
    }
}
