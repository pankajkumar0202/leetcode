class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        
        Map<Integer,Integer>mp = new HashMap<>();
        for(int i = 0; i<nums.length; i++) {
           mp.put(nums[i],i);
        }

        for(int i = 0; i<op.length; i++) {

            if(mp.containsKey(op[i][0])) {
               
               int j = mp.get(op[i][0]);
               nums[j] = op[i][1];
               mp.remove(op[i][0]);
               mp.put(nums[j], j);

            }   
        }
        return nums;    
    }
}