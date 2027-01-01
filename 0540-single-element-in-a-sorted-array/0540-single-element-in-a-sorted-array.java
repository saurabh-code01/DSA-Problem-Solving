class Solution {
    public int singleNonDuplicate(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        
        
        int idx=0,st=0,ed=nums.length-1;
        while(st<=ed){
            int mid=st+(ed-st)/2;
            //  boundary cases
            if(nums[ed]!=nums[ed-1]){
                return nums[ed];
            }

            if(nums[st]!=nums[st+1]){
                return nums[st];
            }
            if(nums[mid]!=nums[mid-1] && nums[mid]!=nums[mid+1]){
                idx=mid;
                break;
            }
            if((st+mid)%2==0){
                // even patch
                if(nums[mid]==nums[mid-1]){ // go left 
                    ed=mid-2;
                }
                else{   // go right 
                    st=mid+2;
                }
            }else{ //odd patch 
                if(nums[mid]!=nums[mid-1]){ // go left 
                    ed=mid-1;
                }
                else{   // go right 
                    st=mid+1;
                }
            }        
        } 

        return nums[idx];      
    
        
    }
}