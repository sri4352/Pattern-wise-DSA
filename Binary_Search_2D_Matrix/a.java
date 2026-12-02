package Binary_Search_2D_Matrix;
// search in a 2d matrix(leetcode 2643 and GFG practice)
public class a {
    // GFG solution
    public int count1s(int [] arr)
    {
        int ans =arr.length;
        int i =0;
        int j =arr.length-1;
        while (i<=j)
        {
            int mid =i+(j-i)/2;
            if (arr[mid]==1)
            {
                ans =mid;
                j =mid-1;
            }
            else i =mid+1;
        }
        return arr.length-ans;
    }
    public int rowWithMax1s(int[][] mat) {
        int m = mat.length;
        int n =mat[0].length;
        int max_count =0;
        int idx =-1;
        for (int i =0;i<m;i++)
        {
            int count1 =count1s(mat[i]);
            if (count1>max_count)
            {
                max_count =count1;
                idx =i;
            }
        }
        return idx;
    }

    // leetcode solution
    public int count1(int [] arr)
    {
        int count =0;
        for (int i : arr) {
            if (i== 1) count++;
        }
        return count;
    }
    public int[] rowAndMaximumOnes(int[][] mat) {
        int max_count =0;
        int idx =-1;
        for (int i =0;i<mat.length;i++)
        {
            int count =count1(mat[i]);
            if (count>max_count)
            {
                max_count =count;
                idx =i;
            }
        }
        return new int[]{idx,max_count};
    }
}


