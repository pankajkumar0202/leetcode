class Solution {
    public int[] corpFlightBookings(int[][] nums, int n) {

        int arr [] = new int[n];
        boolean arr1 [] = new boolean[n];
        
        for(int i = 0; i<nums.length; i++) {

            for(int j = nums[i][0]-1; j<=nums[i][1]-1; j++) {

                if(arr1[j] == true) {
                   arr[j] += nums[i][2]; 
                }
                else{
                  arr[j] = nums[i][2];
                }
                arr1[j]= true;   
            }
        }

        return arr;
    }
}