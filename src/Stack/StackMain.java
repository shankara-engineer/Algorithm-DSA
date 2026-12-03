package Stack;

public class StackMain {
    public static void main(String[] args) {
        Stack st = new Stack();
        st.display();
        System.out.println("Stack IsEmpty: "+st.isEmpty());
        st.push(10);
        st.push(20);
        st.push(60);
        st.push(90);
        st.display();
        System.out.println("Is Empty: "+st.isEmpty());
        System.out.println("Peek: "+st.peek());
        System.out.println("Position 1: "+st.peek(1));
        System.out.println("Position 2: "+st.peek(2));
        System.out.println("Position 3: "+st.peek(3));
        System.out.println("Position 4: "+st.peek(4));
        System.out.println("Position 5: "+st.peek(5));
        System.out.println("Stack size:"+st.size());
        st.display();
      
        System.out.println("Pop: "+st.pop());
        System.out.println("Pop: "+st.pop());
        System.out.println("Pop: "+st.pop());
        System.out.println("Pop: "+st.pop());
        System.out.println("Pop: "+st.pop());
        st.display();
    }
}
