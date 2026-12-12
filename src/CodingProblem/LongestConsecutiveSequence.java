/*
Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.

You must write an algorithm that runs in O(n) time.

Example 1:

Input: nums = [100,4,200,1,3,2]
Output: 4
Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4. */
package CodingProblem;
import java.util.*;
public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[] nums={00,4,200,1,3,2};
        int result = longestConsecutive(nums);
        System.out.println(result);
    }
     public static  int longestConsecutive(int[] nums) {
        if(nums==null || nums.length==0){
            return 0;
        }
        HashSet<Integer> st = new HashSet<Integer>();
        int maxCount=1;
        for(int n:nums){
            st.add(n);
        }

        for(int s:st){
            int count=1;
            int currentElemnt=s;
            if(st.contains(currentElemnt-1)){
                continue;
            }
            else{
               while(st.contains(currentElemnt+1)){
                    count++;
                    currentElemnt=currentElemnt+1;

                }
                maxCount= Math.max(maxCount,count);
            }
            }
             return maxCount;
        }
       
}
