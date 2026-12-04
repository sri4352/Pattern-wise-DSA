package Binary_Search_2D_Matrix;
// search in a 2D Matrix 2(leetcode 240 and GFG practice)
public class c {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n =matrix[0].length;
        int row =0;
        int column =matrix[0].length-1;
        while (row<n && column>=0)
        {
            if (matrix[row][column]==target)return true;
            else if (matrix[row][column]<target) {
                row++;
            }
            else  column--;
        }
        return false;
    }
}
