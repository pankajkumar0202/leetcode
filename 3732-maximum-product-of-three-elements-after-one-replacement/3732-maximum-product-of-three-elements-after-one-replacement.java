class Solution {
    public long maxProduct(int[] nums) {
        long ans = 0;
        long max = 0;
        long max2 = 0;

        for(int i = 0; i<nums.length; i++) {
            if(nums[i] < 0) {
                nums[i] *= -1;
            }
        }
        Arrays.sort(nums);
        max = nums[nums.length-1];
        max2 = nums[nums.length-2];
        ans = max*max2;

        if(ans < 0)  ans *= -100000;
        else  ans *= 100000;

        return ans;
    
    }
}