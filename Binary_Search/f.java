package Binary_Search;
// minimum in rotated sorted array(leetcode 153 and GFG practice)
public class f {
    public int findMin(int[] nums) {
        int min =Integer.MAX_VALUE;
        int n =nums.length;
        int low =0;
        int high =nums.length-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (nums[low]<=nums[mid])
            {
                if (nums[low]<min)
                {
                    min =nums[low];
                }
                low =mid+1;
            }
            else
            {
                if (nums[mid]<min)
                {
                    min =nums[mid];
                }
                high =mid-1;
            }
        }
        return min;
    }
}
