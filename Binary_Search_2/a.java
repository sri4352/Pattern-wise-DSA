package Binary_Search_2;

import java.util.Arrays;

// aggressive cows(GFG practice)
public class a {
    public boolean isPossible(int [] arr,int cows,int distance)
    {
        int total_cow =1;
        int position =arr[0];
        for (int i =1;i<arr.length;i++)
        {
            if (arr[i]-position>=distance)
            {
                total_cow++;
                position =arr[i];
                if (total_cow>=cows)break;
            }
        }
        return total_cow>=cows;
    }
    public int aggressiveCows(int[] arr, int k) {
        int max_value =Arrays.stream(arr).max().getAsInt();
        int min_value =Arrays.stream(arr).min().getAsInt();
        Arrays.sort(arr);
        int low =1;
        int ans =-1;
        int high = max_value-min_value;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (isPossible(arr,k,mid))
            {
                ans =mid;
                low =mid+1;
            }
            else high =mid-1;
        }

        return ans;
    }
}


