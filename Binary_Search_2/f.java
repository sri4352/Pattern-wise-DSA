package Binary_Search_2;
// split array largest sum(leetcode 410)
public class f {
    public boolean is_possible(int [] arr,int check,int k)
    {
        int count =1;
        int total_sum =0;
        for (int i =0;i<arr.length;i++)
        {
            if (arr[i]+total_sum<=check)
            {
                total_sum+=arr[i];
            }
            else
            {
                count++;
                total_sum =arr[i];
            }
        }
        return count<=k;
    }
    public int splitArray(int[] nums, int k) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        int max = Integer.MIN_VALUE;
        for (int num : nums) {
            max = Math.max(max, num);
        }
        int low =max;
        int high =sum;
        int ans =low;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if(is_possible(nums,mid,k))
            {
                ans =mid;
                high =mid-1;
            }
            else low =mid+1;
        }
        return ans;
    }
}
