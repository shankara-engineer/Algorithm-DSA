package Queue;
public class Queue {
    int size;
    int[] queue;
    int front;
    int rare;

    Queue(int size){
        this.size=size;
        this.queue = new int[size];
        this.front = -1;
        this.rare = -1;
    }

    public void enequeue(int data){
        if(isFull()){
            System.out.println("Queue is Full");
            return;
        }
        else{
            rare++;
            queue[rare] = data;
            System.out.println(data+" Inserted");
        }
    }

    public int dequeue(){
        if(isEmpty()){
            
            System.out.println("Queue is Empty");
            return -1;
        }
        else{
            front++;
            return queue[front];
        }
    }

    public boolean isEmpty(){
        return rare==front;
    }
    public boolean isFull(){
        return rare==size-1;
    }

    public int first(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return -1;
        }
        else{
            return queue[front+1];
        }
    }
    public int rare(){
       if(isEmpty()){
            System.out.println("Queue is Empty");
            return -1;
        }
        return  queue[rare];
    }

    public void display(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return ;
        }
        System.out.println("Front");
        for(int i=front+1; i<=rare; i++){
            System.out.println(queue[i]);
            System.out.println("------");
        }
        System.out.println("reare");
    }
}
