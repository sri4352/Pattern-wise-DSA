package Binary_Search_2;

import java.util.Arrays;

// painter partition problem / split array largest sum
// (GFG practice)
public class e {
    public boolean isPossible(int[] arr,int check,int k)
    {
        int total_painter =1;
        int time =0;
        for (int i =0;i<arr.length;i++)
        {
            if (arr[i]+time<=check)
            {
                time+=arr[i];
            }
            else
            {
                time =arr[i];
                total_painter++;
            }
        }
        return total_painter<=k;

    }
    public int minTime(int[] arr, int k) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        int max = Integer.MIN_VALUE;
        for (int num : arr) {
            max = Math.max(max, num);
        }
        int low =max;
        int high =sum;
        int ans =low;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if(isPossible(arr,mid,k))
            {
                ans =mid;
                high =mid-1;
            }
            else low =mid+1;
        }
        return ans;
    }
}
