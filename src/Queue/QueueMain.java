package Queue;

public class QueueMain {
    public static void main(String[] args) {
        Queue queue= new Queue(5);
        System.out.println("Is Empty: "+queue.isEmpty());
        queue.enequeue(10);
        queue.enequeue(20);
        queue.enequeue(30);
        queue.display();
        queue.dequeue();
        queue.display();

        QueueUsingLinkedList queueLi = new QueueUsingLinkedList();
        System.out.println("Queue is Empty: "+queueLi.isEmpty());
        System.out.println("Queue size: "+queueLi.size());
        queueLi.enqueue(10);
        queueLi.enqueue(20);
        queueLi.enqueue(30);
        queueLi.enqueue(40);
        System.out.println("Queue is Empty: "+queueLi.isEmpty());
        System.out.println("Queue size: "+queueLi.size());
        queueLi.display();
        queueLi.dequeue();
        queueLi.dequeue();
        queueLi.dequeue();
        queueLi.dequeue();
        queueLi.dequeue();
        System.out.println("Queue is Empty: "+queueLi.isEmpty());
        System.out.println("Queue size: "+queueLi.size());
        queueLi.display();

    }
    
}
