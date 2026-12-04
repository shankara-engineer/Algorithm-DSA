package Queue;

public class CircularQueueMain {
    public static void main(String[] args) {
        CircularQueue circularQueue = new CircularQueue(5);
        circularQueue.dispaly();
        circularQueue.enqueue(10);
        circularQueue.enqueue(20);
        circularQueue.enqueue(30);
        System.out.println(circularQueue.rare());
        circularQueue.dispaly();

        circularQueue.dequeue();
        circularQueue.dequeue();
        circularQueue.enqueue(40);
        circularQueue.enqueue(50);
        circularQueue.enqueue(60);
        circularQueue.dispaly();
        
        
    }
}
