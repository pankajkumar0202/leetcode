class Solution {
    public int findMirrorException(int[] nums) {

        Map<Integer,Integer>mp = new HashMap<>();

        for(int i = 0; i<nums.length; i++) {
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
          
        String s = "";
        int temp = 0;
        int ans = -1;
        for(int i = 0; i<nums.length; i++) {

            StringBuilder sb = new StringBuilder();
            sb.append(nums[i]);
            sb.reverse();
            s = sb.toString();
            temp = Integer.parseInt(s);

            if(nums[i] != 0 && !mp.containsKey(temp))  {
               return nums[i];
               
            }
            
        }

        return ans;
    }
}