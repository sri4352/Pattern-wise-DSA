package Binary_Search;

import java.util.Arrays;

// capacity to ship packages within D days(leetcode 1011 and GFG practice)
public class r {
    public boolean is_Possible(int [] arr,int capacity,int days)
    {
        int total_day =1;
        int total_capacity =0;
        for (int i =0;i<arr.length;i++)
        {
            if (total_capacity+arr[i]>capacity)
            {
                total_day++;
                total_capacity =arr[i];
            }
            else
            {
                total_capacity+=arr[i];
            }
        }
        return total_day<=days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int low = Arrays.stream(weights).max().getAsInt();
        int high = Arrays.stream(weights).sum();
        int ans =-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (is_Possible(weights,mid,days))
            {
                ans =mid;
                high =mid-1;
            }
            else low =mid+1;
        }
        return ans;
    }
}
