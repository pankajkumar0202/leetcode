class Solution {
    public long extremumRatioSum(int[] nums) {
        
        long sum = 0;
        int c = 0;

        for(int i = 1; i<nums.length; i++) {

          if(nums[i] == nums[i-1])  c++;

          else c = 0;
           
           sum += c;

        }

        return sum+nums.length;
    }
}