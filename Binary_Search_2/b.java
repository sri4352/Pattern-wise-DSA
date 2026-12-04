package Binary_Search_2;

// book allocation problem(GFG practice)

import java.util.Arrays;

public class b
{
    public boolean is_possible_pages(int [] arr,long pages,long k)
    {
        int student =1;
        long total_pages =0;
        for (int i =0;i< arr.length;i++)
        {
            if (total_pages+arr[i]<=pages)
            {
                total_pages+=arr[i];
            }
            else
            {
                total_pages =arr[i];
                student++;
            }
        }
        return student<=k;
    }
    public int findPages(int[] arr, int k) {
        if (k > arr.length) return -1;
        long low = Arrays.stream(arr).max().getAsInt();
        long high = Arrays.stream(arr).asLongStream().sum();
        long ans =low;
        while (low<=high)
        {
            long mid =low+(high-low)/2;
            if (is_possible_pages(arr,mid,k))
            {
                ans =mid;
                high =mid-1;
            }
            else low =mid+1;
        }
        return (int)ans;
    }
}

