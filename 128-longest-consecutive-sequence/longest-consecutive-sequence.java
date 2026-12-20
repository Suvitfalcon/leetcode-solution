class Solution {
    public int longestConsecutive(int[] nums) {
        Set <Integer> in=new HashSet<>();
        
        for(int i:nums){
            in.add(i);
        }
        int max=0;
            for (int i:in){
        if(!in.contains(i-1)){
            int count=1;
            int conti=i;
            while(in.contains(conti+1)){
                count++;
                conti++;
            }
            max=Math.max(max,count);
        
            }
        }
        return max;
        
    }
}