package Queue;

/*
 Approach
 1. One array location is left Empty  
 bcoz : to handel empty and full case
 2 .
 */
public class CircularQueue {
    int size;
    int rare;
    int front;
    int[] queue;

    CircularQueue(int size) {
        this.size = size;
        queue = new int[size];
        this.rare = 0;
        this.front = 0;
    }

    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queuen is full");
            return;
        } 
        else {
            rare=(rare+1)%size;
            queue[rare] = data;
        }

    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Is Empty");
            return -1;
        } else {

            front = front + 1 % size;
            return queue[front];
        }
    }
    // check for if queue is full
    // queue becomes full when the next posn of rare becomes equal to front

    public boolean isFull() {
        return (rare + 1) % size == front;
    }

    public boolean isEmpty() {
        return rare == front;
    }

    public int front() {
        if (isEmpty()) {
            System.out.println("Queue Is Empty");
            return -1;
        } else {
            return queue[front + 1];
        }
    }

    public int rare() {
        if (isEmpty()) {
            System.out.println("Queue Is Empty");
            return -1;
        } else {
            return queue[rare];
        }
    }

    public void dispaly() {
        System.out.print("Queue Element: [");
        if (isEmpty()) {
            System.out.print("null");
        }
     /*    else{
            int temp = front;
            while(temp!=rare){
                System.out.print(re);
            } 
        } */
       else{
        int i =(front+1)%size;
        do{
            System.out.print(queue[i]+" ");
            i=(i+1)%size;
        }while(i!=(rare+1)%size);
       }
       System.out.print("]");
       System.out.println();
    }
}
