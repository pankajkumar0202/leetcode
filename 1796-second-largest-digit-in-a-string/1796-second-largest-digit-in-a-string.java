class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int max1 = -1;

         List<Integer>ans = new ArrayList<>();

        for(int i = 0; i<s.length(); i++) {

            if(s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                
               ans.add(s.charAt(i) - '0');
            }  
        }
        for(int i = 0; i<ans.size(); i++) {
            int temp =  ans.get(i);
                if(max < temp) {
                    max1 = max;
                    max = temp;
                }
                else if(max1 < temp && temp != max) {
                    max1 = temp;
                } 
        }

        return max1;
    }
}