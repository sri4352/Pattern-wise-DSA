package Binary_Search;
// square root with Precision(GFG practice)
public class m {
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
    public double squareRoot(int n, int p) {
        double ans =mySqrt(n);
        double increment =0.1;
        for (int i =0;i<p;i++)
        {
            while ((ans+increment)*(ans+increment)<=n)
            {
                ans =ans+increment;
            }
            increment =increment/10;
        }
        return ans;
    }
}
