package Arrays;

import java.util.ArrayList;

public class ArraysQuation {
    public static void main(String[] args) {
       /* int number[] = {70, 85, 90, 55};
       System.out.println( averageOfNumbers(number));
       */ 
      int numbers[] = {45, 67, 100, 52, 99, 120, 50};
      int [] result =returnRangeValues(numbers);
      for(int number : result){
        System.out.print(number+" ");
      }
    }
    /*
    Given the marks of a student, return the average mark. Input to the function:  [70, 85, 90, 55] Return from the 
    function:  75.0
    */

    public static double averageOfNumbers(int [] numbers){
        long sum = 0;
        for(int number : numbers){
            sum += number;
        }
        return sum/numbers.length;
    }

    /*

     Return all numbers that are greater than 50 and less than 100. Input to the function:  [45, 67, 100, 52, 99, 120, 50]
     Return from the function:  [67, 52, 99] 
     
     */
    public static int[] returnRangeValues(int[] numbers)
    {
        ArrayList<Integer> list = new ArrayList<Integer>();
        for(int number : numbers ){
            if(number> 50 && number < 100){
                list.add(number);
            }
        }
        return list.stream().mapToInt(Integer::valueOf).toArray();
    }

    /*
    Return the difference between the largest and the smallest number. Input to the function:  [14, 3, 27, 9] 
    Return from the function:  24
    */

    public static int returnDiffernceLargerSmallerValue(int numbers[]){
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int number : numbers){
            if(number<min){
                min = number;
            }
            if(number > max){
                max = number;
            }
        }
        return max - min;
    }

    /*
    Given marks of a class, return how many students passed. Pass mark is 35. Input to the function:  [40, 22, 35, 90, 18]
     Return from the function:  3 
     
     */
    public static int countOfPassedStudent(int[] marks){
        int count = 0;
        for(int mark : marks){
            if(mark >= 35){
                count ++;
            }
        }
        return count;
    }


    /*
    Return the sum of the numbers at positions 0, 2, 4 and so on. Input to the function:  [10, 3, 20, 7, 30] 
    Return from the function:  60
    
    */

    public static int sumOfPerticularIndex(int numbers[]){
        int sum = 0;
        for(int i=0; i< numbers.length; i+=2){
            sum += numbers[i];
        }
        return sum;
    }


    /*
    Given a week of temperatures, return how many days were hotter than the day before. Input to the
     function:  [30, 32, 31, 35, 36, 34, 37] Return from the function:  4 
    
    */

     public static int returnHotterDayCount(int days[]){
        int count = 0;
        for(int i=0 ; i<days.length-1; i++){
        if(days[i]<days[i+1]){
            count ++;
        }

        }
        return count;
     }
     /*
     Return a new array where every odd number is doubled and every even number is halved. 
     Input to the function:  [4, 7, 10, 3] Return from the function:  [2, 14, 5, 6]
     
     */

     

}
