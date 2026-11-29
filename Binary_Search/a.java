package Binary_Search;
// search insert position(leetcode 35 and GFG practice)
public class a {
    public int searchInsert(int[] nums, int target) {
        int low =0;
        int high =nums.length-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (nums[mid]<target)low =mid+1;
            else {
                high =mid-1;
            }
        }
        return low;
    }
}
