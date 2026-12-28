class Solution {
    public int[] corpFlightBookings(int[][] nums, int n) {

        int arr [] = new int[n];

        for(int i = 0; i<nums.length; i++) {

            for(int j = nums[i][0]-1; j<=nums[i][1]-1; j++) {

                arr[j] += nums[i][2];    
            }
        }

        return arr;
    }
}