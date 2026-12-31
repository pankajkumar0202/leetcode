class Solution {
    public int findCenter(int[][] nums) {

        Map<Integer,Integer>mp = new HashMap<>();
        int n = nums.length;

        for(int i = 0; i<nums.length; i++) {
            mp.put(nums[i][0], mp.getOrDefault(nums[i][0], 0) +1);
            mp.put(nums[i][1], mp.getOrDefault(nums[i][1], 0) +1);
        }
        for(int i: mp.keySet()) {
            if(mp.get(i) == n) {
                return i;
            }
        }

        return 1;
    }
}