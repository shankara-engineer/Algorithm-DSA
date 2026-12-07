package Queue;

public class DeQueueArray {
    int front;
    int rare;
    int size;
    int[] dequeue;

    DeQueueArray(int size){
        this.size = size;
        this.dequeue = new int[size];

        //Intially
        front = -1;
        rare = -1; 
    }


    public void insertFront(int data){
        if((front == 0 && rare == size-1) || front == rare+1 ){
            System.out.println("DeQueue is overflow");
            return;
        }
        if(front == -1){
            front = rare =0;
        }

        else if(front == 0){
            front = size-1;
        }
        else{
            front--;
        }
        dequeue[front] = data;
    }


    public void insertRare(int data){
        // step 1 check over flow
        if(front == 0 && rare == size-1 || front == rare+1){
             System.out.println("DeQueue is overflow");
            return;
        }
        // step 2 if empty insert 
        if(front == -1){
            front = rare =0;
        } 
        // 3 circular movment
        else if(rare == size-1){
            rare =0;
        }
        else{
            rare++;
        }

        dequeue[rare] = data;
    }

    public int deleteRear(){
        // step 1 check for underflow
        if(rare == -1){
            System.out.println("Underflow");
            return -1;
        }
        int val = dequeue[rare];

        // step 2 : sigle element

        if(front == rare){
            front = rare = -1;
        }

        // step 3: circular movment
        else if(rare == 0){
            rare =size-1;
        }
        // move
        else{
            rare--;
        }
        return val;
    }


    public int deleteFront(){
        // step 1:Under flow

        if(front == -1){
            System.out.println("Underflow");
            return -1;
        }
        int val = dequeue[front];

        // single elemnet
        if(front == rare){
            front = rare =-1;
        }

        else if(front == size-1){
            front =0;
        }

        else{
            front++;
        }
        return  val;
    }

    public void display(){

        if(front == -1){
            System.out.println("Dequeue is empty");
            return ;
        }
        System.out.print("Dequeue : ");
        int i = front;

        while(true){
            System.out.print(dequeue[i]+" ");
            if(i==rare){
                break;
            }
            i=(i+1)%size;
        }
        System.out.println();
    }
}
