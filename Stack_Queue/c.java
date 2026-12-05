package Stack_Queue;
class myQueue {
    int [] arr;
    int front =-1;
    int rear =-1;
    int size =0;
    public myQueue(int n) {
        arr =new int[n];
    }

    public boolean isEmpty() {
        return size==0;
    }

    public boolean isFull() {
        return size ==arr.length;
    }

    public void enqueue(int x) {
        if (isFull())return;
        if (front ==-1 && rear ==-1)
        {
            front++;
            rear++;
            arr[rear] =x;
        }
        else
        {
            rear = (rear + 1) % arr.length;
            arr[rear] =x;
        }
        size++;
    }

    public void dequeue() {
        if (isEmpty())return;
        if (front== rear)
        {
            front =-1;
            rear =-1;
        }
        else front = (front + 1) % arr.length;
        size--;
    }

    public int getFront() {
        if (isEmpty())return -1;
        return arr[front];
    }

    public int getRear() {
        if (isEmpty())return -1;
        return arr[rear];
    }
}

public class c {

}

