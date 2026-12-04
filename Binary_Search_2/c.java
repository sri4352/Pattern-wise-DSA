package Binary_Search_2;

import java.util.Arrays;
import java.util.OptionalLong;

// maximum candies allocation(leetcode 2226)
public class c {
    public boolean is_Possible(int[] arr,long k,int candies)
    {
        long total_children =0;
        for (int i =0;i< arr.length;i++)
        {
            total_children+=arr[i]/candies;
            if (total_children>=k)return true;
        }
        return false;
    }
    public int maximumCandies(int[] candies, long k) {
        int max = candies[0];
        for (int i = 1; i < candies.length; i++) {
            if (candies[i] > max) {
                max = candies[i];
            }
        }
        int low =1;
        int high =max;
        int ans =0;
        while (low<= high)
        {
            int mid =low+(high-low)/2;
            if (is_Possible(candies,k,mid))
            {
                ans =mid;
                low =mid+1;
            }
            else
            {
                high = mid - 1;
            }
        }
        return ans;
    }
}

