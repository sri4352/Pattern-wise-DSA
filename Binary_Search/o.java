package Binary_Search;

import java.util.Arrays;

// koko eating banana(leetcode 875 and GFG practice)
public class o {
    public boolean is_Possible(int[] arr,int time,int deadline)
    {
        long total_time =0;
        for (int i =0;i<arr.length;i++)
        {
            total_time+=arr[i]/time;
            if (arr[i]%time!=0)
            {
                total_time++;
            }
        }
        return total_time<=deadline;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low =1;
        int high = Arrays.stream(piles).max().getAsInt();
        int ans =-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (is_Possible(piles,mid,h))
            {
                ans =mid;
                high =mid-1;
            }
            else low =mid+1;
        }
        return ans;
    }
}
