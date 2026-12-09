class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer>mp = new HashMap<>();
        int j = 0;
        int max = 0;


        for(int i = 0; i<s.length(); i++) {
            char ch = s.charAt(i);
            mp.put(ch,mp.getOrDefault(ch,0)+1);

            while(mp.get(ch) > 1) {
                mp.put(s.charAt(j),mp.getOrDefault(s.charAt(j),0)-1); 
                j++;
            }
            max = Math.max(max,i-j+1);


        }
        return max;
    }
}