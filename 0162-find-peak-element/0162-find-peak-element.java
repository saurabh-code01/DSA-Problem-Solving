class Solution {
    public int findPeakElement(int[] nums) {
        if(nums.length==1){
            return 0;
        }
        int idx=0,st=0,ed=nums.length-1;
        if(nums[st]>nums[st+1]){  //boundary case 
            return st;
        }
        if(nums[ed]>nums[ed-1]){   // boundary case
            return ed;
        }
        while(st<=ed){
            int mid=st+(ed-st)/2;
            // boundary cases
            if(mid==0 && nums[mid]>nums[mid+1]){
                return mid;
            }
            if(mid==nums.length-1 && nums[mid]>nums[mid-1]){
                return mid;
            }
            if(0<mid && mid<nums.length-1){
                if(nums[mid]>nums[mid-1] && nums[mid]>nums[mid+1]){
                    idx=mid;
                    break;
                }    
            }

            // go the side where greater than mid exists 
            if(nums[mid]<nums[mid+1]){
                // go right
                st=mid+1;
            }else{
                ed=mid-1;
            }
        }
        return idx;
        
    }
}