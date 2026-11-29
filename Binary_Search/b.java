package Binary_Search;

import java.util.ArrayList;
import java.util.Arrays;

// first and last position of element in a sorted array(leetcode and GFG practice)
public class b {

    // first approach using lower bound and upper bound
    ArrayList<Integer> find(int arr[], int x) {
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
        if (arr[low]!=x || low==arr.length)return new ArrayList<>(Arrays.asList(-1,-1));
        int first =low;
        low =0;
        high =arr.length-1;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (arr[mid]>x)
            {
                high =mid-1;
            }
            else
            {
                low =mid+1;
            }
        }
        return new ArrayList<>(Arrays.asList(first,low-1));
    }

    // 2nd approach find first and last position one by one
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
    public int[] searchRange(int[] nums, int target) {
        if (first_position(nums,target)==-1)return new int[]{-1,-1};
        return new int[]{first_position(nums,target),last_position(nums,target)};
    }
}
