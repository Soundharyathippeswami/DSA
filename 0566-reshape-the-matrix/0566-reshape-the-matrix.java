class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {

        int rows = mat.length;
        int cols = mat[0].length;

        // Check whether reshaping is possible
        if (rows * cols != r * c) {
            return mat;
        }

        // Create new matrix
        int[][] result = new int[r][c];

        int k = 0;

        // Traverse the new matrix
        for (int i = 0; i < r; i++) {

            for (int j = 0; j < c; j++) {

                result[i][j] =
                    mat[k / cols][k % cols];

                k++;
            }
        }

        return result;
    }
}
 