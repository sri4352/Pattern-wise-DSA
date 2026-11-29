package Binary_Search;
// Implement Lower Bound(GFG practice)
public class lower_bound {
    int lowerBound(int[] arr, int target) {
        int low =0;
        int high =arr.length-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (arr[mid]<target)low =mid+1;
            else
            {
                high =mid-1;
            }
        }
        return low;
    }
}
