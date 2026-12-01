package Binary_Search;

import java.util.Arrays;

// smallest divisor for given threshold(leetcode 1283 and GFG practice)
public class q {
    public boolean is_possible(int [] arr,int value,int threshold)
    {
        int total_threshold =0;
        for (int i =0;i<arr.length;i++)
        {
            total_threshold+=arr[i]/value;
            if (arr[i]%value!=0)total_threshold++;
        }
        return total_threshold<=threshold;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low =1;
        int high = Arrays.stream(nums).max().getAsInt();
        int ans =-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (is_possible(nums,mid,threshold))
            {
                ans =mid;
                high =mid-1;
            }
            else low =mid+1;
        }
        return ans;
    }
}
