class Solution {
    public int searchInsert(int[] nums, int target) {
        int st=0,ed=nums.length-1;
        int idx=0;
        while(st<=ed){
            int mid=st+(ed-st)/2;
            if(nums[mid]==target){
                return mid;
            
            }
            else if(nums[mid]>target){
                ed=mid-1;
                idx=mid;
            }
            else{
                st=mid+1;
                idx=mid+1;
            }
        }
        return idx;
        
    }
}