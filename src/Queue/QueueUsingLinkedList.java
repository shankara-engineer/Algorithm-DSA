package Queue;

public class QueueUsingLinkedList {
    int size;
    Node front;
    Node rare;

    QueueUsingLinkedList() {
        this.front = null;
        this.rare = null;
        this.size = 0;
    }

    public void enqueue(int data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            this.front = newNode;
            this.rare = newNode;
            size++;
        } else {
            rare.next = newNode;
            rare = rare.next;
            size++;
        }
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        if (rare == front) { // Only single Node is precent.
            int data = front.data;
            rare = null;
            front = null;
            size--;
            return data;

        } else {
            int data = front.data;
            front = front.next;
            size--;
            return data;
        }
    }

    public boolean isEmpty() {
        return rare == null || front == null;
    }

    public int rare() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        } else {
            return rare.data;
        }
    }

    public int front() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        } else {
            return front.data;
        }
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        } else {
            return front.data;
        }
    }

    public void display() {
        System.out.print("Queue Element: [");
        if (isEmpty()) {
           // System.out.print("null");
        } else {
            Node walker = front;
            while (walker != null) {
                System.out.print(walker.data + "->");
                walker = walker.next;
            }
        }
        System.out.print(" null ]");
        System.out.println();
    }

    public int size() {
        return size;
    }
}
