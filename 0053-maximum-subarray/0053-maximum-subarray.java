class Solution {
    public int maxSubArray(int[] nums) {
            
        int max=0,ans=0;
        int curr=0;
        for(int i=0;i<nums.length;i++){
            curr=curr+nums[i];
            if(curr<0){
                curr=0;
            }
            max=Math.max(curr,max);
        }

        if(max==0){
            Arrays.sort(nums);
            ans=nums[nums.length-1];
        }else{
            ans=max;
        }
        return  ans;  
        
    }
    
}