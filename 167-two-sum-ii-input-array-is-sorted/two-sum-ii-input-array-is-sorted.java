class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int right=0;
        int left=numbers.length-1;
        while(right<left){
            int sum=numbers[left]+numbers[right];
            if(sum==target){
                return new int[]{right+1,left+1};
            }
            
                if(sum<target){
                    right++;
                }
                else{
                    left--;
                }
            
                
            }
        return new int[]{1};
        }
        
        
    }
