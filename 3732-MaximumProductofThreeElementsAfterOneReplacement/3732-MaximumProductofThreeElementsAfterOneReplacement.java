// Last updated: 12/12/2026, 1:35:54 PM
1class Solution {
2    public long maxProduct(int[] nums) {
3        int greatest = 0, second_greatest = 0;
4       for(int num : nums){
5        num = Math.abs(num);
6if(num > greatest ){
7    second_greatest = greatest;
8    greatest = num;
9}
10else if(num > second_greatest){
11    second_greatest = num;
12}
13       }
14       return 100000L * greatest * second_greatest;
15    }
16}