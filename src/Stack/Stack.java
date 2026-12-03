package Stack;

public class Stack {

    Node top;
    int size;

    Stack(){
        this.top = null;
        this.size = 0;
    }

    public void push(int data){
        Node newNode = new Node(data);
        if(top==null){
            top=newNode;
            size++;
            return ;
        } 
        else{
            newNode.next = top;
            top = newNode;
            size++;
        }
    }

    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is Empty");
            return -1;
        }
        else{
            int data = top.data;
            top=top.next;
            this.size--;
            return data;
            
        }
    }


    public int peek(){
        if(isEmpty()){
            System.out.println("Stack is ");
            return -1;
        }
        else{
            return top.data;
        }
    }

    public boolean isEmpty(){
        return top==null? true:false;
    }

    public int peek(int position){
        if(position<=0){
            System.out.println("Invalid Position");
            return -1;
        }
        if(position >size){
            System.out.println("Invalid Position");
            return -1;
        }
        Node temp = top;
        while(position>1){
            temp = temp.next;
            position--;
        }
        return temp.data;
    }

    public void display(){
        System.out.print("Stack Element: [");
        if(isEmpty()){
            System.out.print("null");
        }
        else{
            Node temp = top;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
            
        }
        System.out.print("]");
        System.out.println();
    }
    public int size(){
        return this.size;
    }
}
