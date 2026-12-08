// Last updated: 12/8/2026, 12:02:27 PM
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