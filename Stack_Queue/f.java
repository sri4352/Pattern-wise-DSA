package Stack_Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

// implement stack using queue(leetcode 225 and GFG practice)
class MyStack {
    int size;
    Queue<Integer> ans =new LinkedList<>();
    public MyStack() {
        size =0;
    }

    public void push(int x) {
       ans.offer(x);
       size++;
      for (int i =1;i<size;i++)
      {
          ans.offer(ans.poll());
      }
    }

    public int pop() {
        if (size==0)return -1;
        size--;
        return ans.poll();
    }

    public int top() {
        if (size==0)return -1;
        return ans.peek();
    }

    public boolean empty() {
        return size==0;
    }
}

public class f {

}
