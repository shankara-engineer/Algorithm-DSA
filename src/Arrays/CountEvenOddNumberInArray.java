package Arrays;
/*Count how many numbers are odd and how many are even. Return both as [odd, even]. 
Input to the function:  [3, 8, 5, 12, 7] 
Return from the function:  [3, 2] */
public class CountEvenOddNumberInArray {
    public static void main(String[] args) {
        int[] numbers={3, 8, 5, 12, 7};

        int counts[] = countOfEvenOddNumber(numbers);
        System.out.println("Odd Count: "+counts[0]);
        System.out.println("Even Count: " +counts[1]);
    }

   public static int[] countOfEvenOddNumber(int[] numbers){
        int evenCount = 0;
        int oddCount = 0;

        for(int number: numbers){
            if(number % 2 == 0){
                evenCount ++;
            }
            else{
                oddCount ++;
            }
        }
        return new int[]{oddCount,evenCount};

    }
}
