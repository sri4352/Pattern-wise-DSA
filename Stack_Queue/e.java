package Stack_Queue;
// implement queue using linkedlist
class my_Queue {
    Node front;
    Node rear;
    int size;
    public my_Queue() {
        size =0;
    }

    public boolean isEmpty() {
        return  size==0;
    }

    public void enqueue(int x) {
        Node temp =new Node(x);
        if (front==null && rear==null)
        {
            front =temp;
            rear =temp;
        }
        else
        {
          rear.next =temp;
          rear =temp;
        }
        size++;
    }

    public void dequeue() {
        if (size==0)return;
        if (front==rear)
        {
            front =null;
            rear =null;
        }
        else {
            front =front.next;
        }
        size--;
    }

    public int getFront() {
        if (size==0)return -1;
        return front.data;
    }

    public int size() {
      return size;
    }
}
public class e {

}
