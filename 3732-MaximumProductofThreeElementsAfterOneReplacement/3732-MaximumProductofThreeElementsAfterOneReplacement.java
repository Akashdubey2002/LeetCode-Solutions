// Last updated: 12/12/2026, 1:28:26 PM
1class Solution {
2    public long maxProduct(int[] nums) {
3        long number = 100000;
4       int greatest = 0, second_greatest = 0;
5       for(int i = 0; i< nums.length;i++){
6        if(Math.abs(nums[i]) >= greatest){
7             second_greatest = greatest;
8            if(nums[i] < 0){
9                greatest = -1 * nums[i];
10            }
11            else
12            greatest = nums[i];
13
14        }
15        else if((nums[i] < greatest) &&(Math.abs(nums[i]) > second_greatest)){
16            if(nums[i] < 0){
17                second_greatest = -1 * nums[i];
18            }
19            else 
20            second_greatest =  nums[i];
21        }
22
23       }
24       return number * greatest * second_greatest;
25    }
26}