class Solution {
    public void moveZeroes(int[] nums) {
        int idx=0,j=0,temp=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                idx=i;
                j=i+1;
                while(j<nums.length){
                    if(nums[j]!=0){
                        // swap;
                        temp=nums[j];
                        nums[j]=nums[idx];
                        nums[idx]=temp;
                        break;
                    }
                    j++;
                }

            }
        }
        
    }
}