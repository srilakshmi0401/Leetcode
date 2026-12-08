// Last updated: 12/8/2026, 10:25:35 PM
1class Solution {
2    public boolean threeConsecutiveOdds(int[] arr) {
3        int c=0;
4        for(int i=0;i<arr.length;i++){
5          //  int count=0;
6            if(arr[i]%2!=0){
7                c++;
8            
9            }
10            else{
11                c=0;
12            }
13        
14        if(c==3){
15            return true;
16        }
17        }
18    
19            return false;
20        
21    }
22}