package Stack_Queue;

import java.util.ArrayList;
import java.util.List;

public class b {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans =new ArrayList<>();
        int idx =0;
        for (int i =1;i<=n;i++)
        {
            ans.add("Push");
            if (target[idx]!=i)
            {
                ans.add("Pop");
            }
            else idx++;
            if (idx==target.length)break;
        }
        return ans;
    }
}
