package Binary_Search;
// how many times array is rotated(GFG practice)
public class g {
    public int findKRotation(int arr[]) {
        int high =arr.length-1;
        int low =0;
        int min =Integer.MAX_VALUE;
        int min_index =0;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (arr[low]<=arr[mid])
            {
                if (arr[low]<min)
                {
                    min =arr[low];
                    min_index =low;
                }
                low =mid+1;
            }
            else
            {
                if (arr[mid]<min)
                {
                    min =arr[mid];
                    min_index =mid;
                }
                high =mid-1;
            }
        }
        return min_index;
    }
}
