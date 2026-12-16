package CodingProblem;

public class LeetCodeSolution {

    /*
    Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is missing 
    from the array.
    Example 1:

    Input: nums = [3,0,1]

     Output: 2 
     */
      public int missingNumber(int[] nums) {
        int n = nums.length;
       int actualSum = (n*(n+1))/2;
       int sum = 0;
       for(int num:nums){
        sum +=num;
       }
       return actualSum -sum;
    }
}
