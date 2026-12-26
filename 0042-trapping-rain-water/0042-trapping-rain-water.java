class Solution {
    public int trap(int[] height) {

        List<Integer>ans = new ArrayList<>();
        List<Integer>ans1 = new ArrayList<>();
        int n = height.length;
        int max = 0;
        int max1 = 0;

        for(int i = 0; i<height.length; i++) {

            max = Math.max(max, height[i]);
            ans.add(max);
        }

        for(int i = n-1; i>=0; i--) {

            max1 = Math.max(max1, height[i]);
            ans1.add(max1);
        }

        int res = 0;

        for(int i = 0; i<height.length; i++) {

            res = res + (Math.min(ans.get(i), ans1.get(n-1)) - height[i]);
            n--;
        }

        return res;
        
    }
}