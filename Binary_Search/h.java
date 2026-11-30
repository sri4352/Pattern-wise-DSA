package Binary_Search;
// single elements in a sorted array(leetcode 540 && GFG practice)
public class h {
    public int singleNonDuplicate(int[] nums) {
        int n =nums.length;
        if (nums[0]!=nums[1])return nums[0];
        if (nums[n-1]!=nums[n-2])return nums[n-1];
        if (n==1)return nums[0];
        int left =1;
        int right =n-2;
        while (left<=right)
        {
            int mid =left+(right-left)/2;
            if (nums[mid]!=nums[mid+1] && nums[mid]!=nums[mid-1])return nums[mid];
            if ((mid%2==1 && nums[mid]==nums[mid-1] )|| (mid%2==0 && nums[mid]==nums[mid+1]))left =mid+1;
            else right =mid-1;
        }
        return -1;
    }
}
