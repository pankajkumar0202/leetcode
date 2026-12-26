class Solution {
    public int longestBeautifulSubstring(String s) {
        int c = 1;
        int c1 = 1;
        int max = 0;

        for(int i = 1; i<s.length(); i++) {

            int temp = s.charAt(i);
            int temp1 = s.charAt(i-1);

            if(temp == temp1) {
              c++;
            }
            else if(temp1 < temp) {
                c++;
                c1++;
            }
            else{
                c = 1;
                c1 = 1;
            }
            
            if(c1 == 5)
            max = Math.max(max, c);           
        }

        return max;
    }
}