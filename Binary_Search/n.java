package Binary_Search;
// nth root of a number
public class n {
    public int nthRoot(int n, int m) {
        if(m==0)return 0;
        int low =1;
        int high =m;
        while (low<=high)
        {
            int mid =low+(high-low)/2;
            if (Math.pow(mid,n)==m)return mid;
            else if (Math.pow(mid,n)<m)low =mid+1;
            else high =mid-1;
        }
        return -1;
    }
}
