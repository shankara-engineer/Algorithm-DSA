package CodingProblem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class LeetCodeSolution {

    /*
     * Given an array nums containing n distinct numbers in the range [0, n], return
     * the only number in the range that is missing
     * from the array.
     * Example 1:
     * 
     * Input: nums = [3,0,1]
     * 
     * Output: 2
     */
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int actualSum = (n * (n + 1)) / 2;
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return actualSum - sum;
    }

    /*
     * 15. 3Sum
     * Given an integer array nums, return all the triplets [nums[i], nums[j],
     * nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] +
     * nums[k] == 0.
     * 
     * Notice that the solution set must not contain duplicate triplets.
     * 
     * Example 1:
     * 
     * Input: nums = [-1,0,1,2,-1,-4]
     * Output: [[-1,-1,2],[-1,0,1]]
     * Explanation:
     * nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0.
     * nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0.
     * nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0.
     * The distinct triplets are [-1,0,1] and [-1,-1,2].
     * Notice that the order of the output and the order of the triplets does not
     * matter.
     */

      public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>(); 
        if(nums.length<3){
            return result;
        }
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            if(i!=0 && nums[i]==nums[i-1]){
                continue;
            }
            int left =i+1;
            int right = nums.length-1;
           
            while(left<right){

             int sum = nums[i]+nums[left]+nums[right];
            if(sum==0){
               result.add(Arrays.asList(nums[i],nums[left],nums[right]));
               left++;
               right--;
                while(left<right && nums[left]==nums[left-1]){
                    left++;
                }
                while(left<right && nums[right]==nums[right+1]){
                    right--;
                }
            }
            else if(sum<0){
                left++;
            }
            else{
                right--;
            }

            }
            
        }

        return result;
    }
    /* 
238. Product of Array Except Self
 */
    class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];
        for(int i =0; i<nums.length; i++){
            if(i==0){
                prefix[i]=1;
            }
            else{
                prefix[i]=prefix[i-1]*nums[i-1];
            }
        }
        for(int i=nums.length-1;i>=0;i--){
            if(i==nums.length-1){
                suffix[i]=1;
            }
            else{
                suffix[i]=suffix[i+1]*nums[i+1];
            }
        }
        for(int i=0;i<nums.length; i++){
            nums[i]=prefix[i]*suffix[i];
        }
        return nums;
    }
}

/*287. Find the Duplicate Number
 */

    public int findDuplicate(int[] nums) {
        int n=nums.length;
        int[] ans = new int[n+1];
        for(int i=0; i<n; i++){
            if(ans[nums[i]] >0){
                return nums[i];
            }
            else{
                ans[nums[i]]=1;
            }
        }
        return 0;
    }
  /*
  525. Contiguous Array
Given a binary array nums, return the maximum length of a contiguous subarray with an equal number of 0 and 1.

Example 1:

Input: nums = [0,1]
Output: 2
Explanation: [0, 1] is the longest contiguous subarray with an equal number of 0 and 1. */

    
     public int findMaxLength(int[] nums) {
        for(int i=0; i<nums.length; i++){
            if(nums[i]==0){
                nums[i]=-1;
            }
        }
        HashMap<Integer,Integer> map = new HashMap();
        int maxlength = 0;
        int prefixSum = 0;
        map.put(0,-1);
        for(int i =0; i<nums.length; i++){
            prefixSum+=nums[i];
            if(map.containsKey(prefixSum)){
                maxlength = Math.max(maxlength, i-(map.get(prefixSum)));
            }
            else{
                map.put(prefixSum,i);
                
            }
        }
        return maxlength;
    }

    /*
    
    LeetCode 

198. House Robber
    
    */
       public int rob(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        int house1 = nums[0];
        int house2 = Math.max(nums[0], nums[1]);
        for(int i = 2; i<nums.length; i++){
            int profit = Math.max(house2 , nums[i]+house1);
            house1 = house2;
            house2 = profit;
        }
        return house2;
    }

}
