class Solution {
    public int climbStairs(int n) {
        int one=1;
        int two=2;
        if(n<=2){
            return n;
        }
        
        for(int i=3;i<=n;i++){
            int sum=one+two;
            one=two;
            two=sum;
        }
        return two;
        
    }
}