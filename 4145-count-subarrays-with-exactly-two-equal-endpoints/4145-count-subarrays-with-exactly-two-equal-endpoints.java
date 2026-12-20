class Solution {
    public int countSubarrays(int[] nums) {
        Map<Integer,Integer>mp = new HashMap<>();

        for(int i = 0; i<nums.length; i++) {
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }

        int sum = 0;
        for(int i: mp.keySet()) {
            int val = mp.get(i);
            sum += val - 1;
        }

        return sum;
    }
}