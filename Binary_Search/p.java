package Binary_Search;

import java.util.Arrays;
// minimum days to make m bouquets(leetcode 1482 and GFG practice)
public class p {
    public boolean is_Possible(int [] arr,int day,int m,int k)
    {
        int total_bouquets =0;
        int count =0;
        for (int i =0;i<arr.length;i++)
        {
            if (arr[i]<=day)
            {
                count++;
            }
            else
            {
                total_bouquets +=count/k;
                count =0;
            }
        }
        total_bouquets+=count/k;
        return total_bouquets>=m;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        if ((long) m*k>bloomDay.length)return -1;
        int low =Arrays.stream(bloomDay).min().getAsInt();
        int high = Arrays.stream(bloomDay).max().getAsInt();
        int ans =high;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (is_Possible(bloomDay,mid,m,k))
            {
                ans =mid;
                high =mid-1;
            }
            else low =mid+1;
        }
        return ans;
    }
}
