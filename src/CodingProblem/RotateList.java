package CodingProblem;

public class RotateList {
    public static void main(String[] args) {
        
    }
    
    /* Given the head of a linked list, rotate the list to the right by k places.
    
        Input: head = [1,2,3,4,5], k = 2
        Output: [4,5,1,2,3]
    */
    

    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || k == 0 ){
           return  head;
        }
        int numberOfNode = 0;
        ListNode curr = head;
        while(curr != null){
            numberOfNode++;
            curr = curr.next;
        }
        k = k % numberOfNode;
        if(k == 0){
            return head;
        }
        curr = head;
        for(int i=1; i<=k; i++){
            curr = curr.next;
        }
        ListNode temp = head;
        while(curr.next != null){
            temp = temp.next;
            curr = curr.next;
        }
        curr.next = head;
        head = temp.next ;
        temp.next = null;
        return head;

    }
   class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}     
}
