public class Matrix2D {

    public static void main(String[] a) {
        int[][] arr = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        int target = 10;

        int[] ans = search(arr, target);

        System.out.println("Row: " + ans[0] + " Col: " + ans[1]);
    }

    // Binary search in row
    public static int[] binary(int[][] matrix, int row, int cstart, int cend, int target) {
        while (cstart <= cend) {
            int mid = cstart + (cend - cstart) / 2;

            if (matrix[row][mid] == target) {
                return new int[]{row, mid};
            }

            if (matrix[row][mid] < target) {
                cstart = mid + 1;
            } else {
                cend = mid - 1;
            }
        }
        return new int[]{-1, -1};
    }

    // Main search function
    public static int[] search(int[][] matrix, int target) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        if (rows == 0) {
            System.out.println("Insert elements in matrix");
            return new int[]{-1, -1};
        }

        if (rows == 1) {
            return binary(matrix, 0, 0, cols - 1, target);
        }

        int rowStart = 0;
        int rowEnd = rows - 1;
        int cMid = cols / 2;

        // Reduce rows
        while (rowStart < rowEnd - 1) {
            int mid = rowStart + (rowEnd - rowStart) / 2;

            if (matrix[mid][cMid] == target) {
                return new int[]{mid, cMid};
            }

            if (matrix[mid][cMid] < target) {
                rowStart = mid;
            } else {
                rowEnd = mid;
            }
        }

        // Check middle column
        if (matrix[rowStart][cMid] == target) {
            return new int[]{rowStart, cMid};
        }

        if (matrix[rowEnd][cMid] == target) {
            return new int[]{rowEnd, cMid};
        }

        // Case 1
        if (target <= matrix[rowStart][cMid - 1]) {
            return binary(matrix, rowStart, 0, cMid - 1, target);
        }

        // Case 2
        if (target >= matrix[rowStart][cMid + 1] && target <= matrix[rowStart][cols - 1]) {
            return binary(matrix, rowStart, cMid + 1, cols - 1, target);
        }

        // Case 3
        if (target <= matrix[rowEnd][cMid - 1]) {
            return binary(matrix, rowEnd, 0, cMid - 1, target);
        }

        // Case 4
        else {
            return binary(matrix, rowEnd, cMid + 1, cols - 1, target);
        }
    }
}