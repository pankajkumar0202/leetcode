class Solution {
    public void setZeroes(int[][] matrix) {

        int n = matrix.length;
        int m = matrix[0].length;
        boolean[] arr = new boolean[n];
        boolean[] arr1 = new boolean[m];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(matrix[i][j] == 0) {
                    arr[i] = true;
                    arr1[j] = true;
                        
                }
            }
        }
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(arr[i] == true || arr1[j] == true) {
                    matrix[i][j] = 0;      
                }

            }
        }
    }
}