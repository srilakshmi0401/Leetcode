// Last updated: 12/21/2026, 8:53:21 PM
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int s=0;
4        for(int i=0;i<nums.length;i++){
5           s+=nums[i];
6           nums[i]=s;
7    }
8    
9    return nums;
10}
11}