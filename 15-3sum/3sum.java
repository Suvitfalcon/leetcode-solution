class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
    
        for (int i=0;i<nums.length;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            
            int a=i+1;
            int b=nums.length-1;
            while(a<b){
                int sum=nums[a]+nums[i]+nums[b];
                if(sum==0){
                    res.add(Arrays.asList(nums[a],nums[i],nums[b]));
                
                a++;
                b--;
                
            
            while(a<b && nums[a]==nums[a-1]){
                a++;
            }
            while(a<b && nums[b]==nums[b+1]){
                b--;
            }
                }
            
            else if(sum<0){
                a++;
            }
            
            else{
                b--;
            
            
            }
        }
        }
        
        return res;
        
    }
    }