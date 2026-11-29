package Binary_Search;
// binary search(leetcode and GFG practice)
public class basic {
    // leetcode solution
    public int Binary_Search(int [] arr,int low, int high, int target)
    {
        if (low>high)return -1;
        int mid =low+(high-low)/2;
        if (arr[mid]==target)return mid;
        else if (arr[mid]<target) {
            return Binary_Search(arr,mid+1,high,target);
        }
        else return Binary_Search(arr,low,mid-1,target);
    }
    public int search(int[] nums, int target) {
        return Binary_Search(nums,0, nums.length-1,target);
    }

    // GFG solution
    public int binarySearch(int[] arr, int k) {
        int low =0;
        int high =arr.length-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (arr[mid]==k)return mid;
            else if (arr[mid]<k) {
                low =mid+1;
            }
            else high =mid-1;
        }
        return -1;
    }
}
