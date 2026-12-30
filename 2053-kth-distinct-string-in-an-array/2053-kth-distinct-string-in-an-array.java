class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String,Integer>mp = new LinkedHashMap<>();

        for(int i = 0; i<arr.length; i++) {
            mp.put(arr[i], mp.getOrDefault(arr[i], 0) + 1);
            
        }
         
        String res = "";
        int c = 0;

        for(String i: mp.keySet()) {

            int val = mp.get(i);
            if(val == 1) {
                c++;
            }
            if(c == k) {
                res = i;
                break;
            }
        }
        
        return res;
    }
}