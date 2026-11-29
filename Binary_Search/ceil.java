package Binary_Search;
//Ceil in Sorted Array(GFG practice)
public class ceil {
    public int findCeil(int[] arr, int x) {
        int low =0;
        int high =arr.length-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (arr[mid]<x)low =mid+1;
            else
            {
                high =mid-1;
            }
        }
        return low ==arr.length?-1:low;
    }
}
