class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for(int i = 0; i<nums.length; i++) {

           int l = Integer.MIN_VALUE;
           int s = Integer.MAX_VALUE;

           for(int j = i; j<nums.length; j++) {
               l = Math.max(l, nums[j]);
               s = Math.min(s, nums[j]);
               sum += l-s;

           }
        }

        return sum;
    }
}
