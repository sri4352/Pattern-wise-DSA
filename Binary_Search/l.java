package Binary_Search;
// sqrt (leecode 69 and GFG practice)
public class l {
    public int mySqrt(int x) {
        if (x<=1)return x;
        long low =1;
        long high =x/2;
        long ans =1;
        while (low<=high)
        {
            long mid =low+(high-low)/2;
            if (mid*mid<=x)
            {
                ans =mid;
                low =mid+1;
            }
            else high =mid-1;
        }
        return (int)ans;
    }
}
