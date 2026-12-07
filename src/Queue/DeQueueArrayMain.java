package Queue;

public class DeQueueArrayMain {
    public static void main(String[] args) {
        DeQueueArray dq = new DeQueueArray(5);
        System.out.println("Insert from rare");
        dq.insertRare(10);
        dq.insertRare(20);
        dq.insertRare(30);
        dq.insertRare(40);
        dq.display();
        System.out.println("Insert from front");
        dq.insertFront(50);
        dq.insertFront(60);
        dq.insertFront(70);
        dq.display();

        System.out.println("Delete front : "+ dq.deleteFront());
        dq.display();
        System.out.println("Delete rare : "+ dq.deleteRear());
        dq.display();

    }
}
