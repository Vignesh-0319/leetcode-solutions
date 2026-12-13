class NumMatrix {
    int[][] arr;

    public NumMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        arr = new int[rows][cols];

        arr[0][0] = matrix[0][0];

        for (int i = 1; i < rows; i++) {
            arr[i][0] = arr[i - 1][0] + matrix[i][0];
        }

        for (int j = 1; j < cols; j++) {
            arr[0][j] = arr[0][j - 1] + matrix[0][j];
        }

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols; j++) {
                arr[i][j] = matrix[i][j]
                        + arr[i - 1][j]
                        + arr[i][j - 1]
                        - arr[i - 1][j - 1];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        int sum = arr[row2][col2];

        if (row1 > 0) {
            sum -= arr[row1 - 1][col2];
        }
        if (col1 > 0) {
            sum -= arr[row2][col1 - 1];
        }
        if (row1 > 0 && col1 > 0) {
            sum += arr[row1 - 1][col1 - 1];
        }

        return sum;
    }
}