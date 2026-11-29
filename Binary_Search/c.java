package Binary_Search;
//Count Occurrences in Sorted array(GFG practice)
public class c {
    public int first_position(int [] arr,int target) //GFG problem
    {
        int low  =0;
        int high =arr.length-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (arr[mid]==target)
            {
                if (mid==0 || arr[mid]!=arr[mid-1])return mid;
                else
                {
                    high =mid-1;
                }
            } else if (arr[mid]<target) {
                low =mid+1;
            }
            else high =mid-1;
        }
        return -1;
    }
    public int last_position(int [] arr,int target)
    {
        int low  =0;
        int high =arr.length-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (arr[mid]==target)
            {
                if (mid==arr.length-1 || arr[mid]!=arr[mid+1])return mid;
                else
                {
                    low =mid+1;
                }
            } else if (arr[mid]<target) {
                low =mid+1;
            }
            else high =mid-1;
        }
        return -1;
    }
    int countFreq(int[] arr, int target) {
        if (first_position(arr,target)==-1)return 0;
        return last_position(arr,target)-first_position(arr,target)+1;
    }
}
