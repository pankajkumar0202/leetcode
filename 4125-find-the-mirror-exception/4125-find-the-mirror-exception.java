class Solution {
    public int findMirrorException(int[] nums) {

        Map<Integer,Integer>mp = new HashMap<>();

        for(int i = 0; i<nums.length; i++) {
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
          
        
        int temp = 0;
        int ans = -1;
        for(int i = 0; i<nums.length; i++) {
            int rev = 0;
            temp = nums[i];

            while(temp != 0) {

                int ld = temp % 10;
                rev = rev*10 + ld;
                temp /= 10;

            }

            if(nums[i] != 0 && !mp.containsKey(rev))  {
               return nums[i];
               
            }
            
        }

        return ans;
    }
}