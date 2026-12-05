package Stack_Queue;
// stack implementation using array(GFG practice)
class myStack {
    int [] arr;
    int idx;
    public myStack(int n) {
      arr =new int[n];
      idx =-1;
    }
    public boolean isEmpty() {
        return idx ==-1;
    }

    public boolean isFull() {
       return idx == arr.length-1;
    }
    public void push(int x) {
       if(!isFull())
       {
           idx++;
           arr[idx] =x;
       }
    }
    public void pop() {
       if (!isEmpty())
       {
           idx--;
       }
    }
    public int peek() {
        if (!isEmpty())
        {
            return arr[idx];
        }
        return -1;
    }
}
public class a {

}
