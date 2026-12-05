package Stack_Queue;

import java.util.Stack;

class MyQueue {
    Stack<Integer>ans =new Stack<>();
    Stack<Integer>temp =new Stack<>();
    int size;
    public MyQueue() {
        size =0;
    }

    public void push(int x) {
        size++;
        while (!ans.isEmpty())
        {
            temp.push(ans.pop());
        }
        ans.push(x);
        while (!temp.isEmpty())
        {
            ans.push(temp.pop());
        }
    }

    public int pop() {
        if (size==0)return -1;
        size--;
        return ans.pop();
    }

    public int peek() {
        if (size==0)return -1;
        return ans.peek();
    }

    public boolean empty() {
        return size==0;
    }
}
public class g {

}
