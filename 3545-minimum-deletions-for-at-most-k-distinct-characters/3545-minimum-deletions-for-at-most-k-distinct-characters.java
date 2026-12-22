class Solution {
    public int minDeletion(String s, int k) {

       List<Integer>ans = new ArrayList<>();

        Map<Character,Integer>mp = new HashMap<>();

        for(int i = 0; i<s.length(); i++) {

            char ch = s.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0) +1);

        }

        for(char i: mp.keySet()) {
            ans.add(mp.get(i));
        }

        int c = 0;
        Collections.sort(ans);
        int n = ans.size();

        for(int i = 0; i<ans.size(); i++) {
            if(n > k) {
                n -= 1;
                c += ans.get(i);

            }

            else if(n < k) {
                return 0;  
            } 
        }
        return c;  
    }
}