class Solution {
    public int findMin(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        int pidx=0,st=0,ed=nums.length-1;
        while(st<=ed){
            int mid=st+(ed-st)/2;
            if(0<mid   &&  mid<=nums.length-1){
                if(nums[mid-1]>nums[mid]){
                    pidx=mid;
                    break;
                }
                if(nums[mid]>nums[mid+1]){
                    pidx=mid+1;
                    break;
                }
            }

            if(nums[mid]>nums[ed]){
                // go right
                st=mid+1;

            }else{
                // go left
                ed=mid-1;

            }
        }

        return nums[pidx];
        
    }
}