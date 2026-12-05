package Stack_Queue;
// implement stack using linked list
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}

class my_stack {
    Node top;
    int size;
    public my_stack() {
        size =0;
    }

    public boolean isEmpty() {
       return size ==0;
    }

    public void push(int x) {
        Node temp =new Node(x);
        temp.next =top;
        top =temp;
        size++;
    }

    public void pop() {
       if (size==0)return;
      top =top.next;
      size--;
    }

    public int peek() {
       if (size==0)return -1;
       return top.data;
    }

    public int size() {
        return size;
    }
}

public class d {
}
