class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(i > j){
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = temp;
                }
            }
        }
        

        int temp2 = n - 1;
        int half = n / 2;
        for(int j = 0; j < n; j++){
            if(temp2 >= half){
                for(int i = 0; i < n; i++){
                    int temp3 = matrix[i][j];
                    matrix[i][j] = matrix[i][temp2];
                    matrix[i][temp2] = temp3;
                }
            }
            temp2--;
        }
    }
}