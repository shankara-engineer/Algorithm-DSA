package CodingProblem;
import java.util.Arrays;

public class MoveZeroToEnd {
    public static void main(String[] args) {
        System.out.println("hi");
        int[] numbers ={0,0,0,5,6,7};
        moveZeroToEnd(numbers);
       System.out.println( Arrays.toString(numbers));
    }

    public static  void moveZeroToEnd(int[] numbers){
        if(numbers==null || numbers.length==0){
            return ;
        }
        int i=0;
        int j=0;
        while(i<numbers.length && j<numbers.length ){
            if(numbers[j]!=0){
                numbers[i]=numbers[j];
                i++;j++;
            }
            else{
                j++;
            }
        }
        while (i<numbers.length) {
            numbers[i]=0;
            i++;
        }
    }
}
