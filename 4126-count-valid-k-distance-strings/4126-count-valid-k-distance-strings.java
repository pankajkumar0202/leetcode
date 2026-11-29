class Solution {
    public int countValidStrings(int n, int k) {
        long ans = 1;
        int c = 0;
        while(n != 0) {
            if(c < k) {
               ans = (ans * 26)%1000000007;
            }
            else{
                ans = (ans * 25)%1000000007;
            }
            n--;
            c++;

        }
        return (int)ans;
    }
}