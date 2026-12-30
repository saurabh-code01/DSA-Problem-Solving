class Solution {
    private int binarysearch(int[] nums,int target,int st,int ed){
        while(st<=ed){
            int mid=st+(ed-st)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]>target){
                ed=mid-1;
            }
            else{
                st=mid+1;
            }
        }
        return -1;
    }
    public int search(int[] nums, int target) {
        if(nums.length==1){
            if(nums[0]==target){
                return 0;
            }
            return -1;
        }
        int brk=0;
        // finding pivot or break point 
        /*for(int i=nums.length-1;i>0;i--){
            if(nums[i]<nums[i-1]){
                brk=i;
            }
        }*/

        int st=0,ed=nums.length-1;
        while(st<=ed){
            int mid=st+(ed-st)/2;
            if(mid==0 && nums[mid]>nums[mid+1]){
                brk=mid+1;
                break;
            }
            if(mid==nums.length-1 && nums[mid-1]>nums[mid]){
                brk=mid;
                break;
            }
            if(0<mid && mid<nums.length-1){
                if(nums[mid-1]>nums[mid]){
                    brk=mid;
                    break;
                }
                if(nums[mid]>nums[mid+1]){
                    brk=mid+1;
                    break;
                }
            }    
            // left
            if(nums[mid]<nums[st]){
                ed=mid-1;
            }
            // right
            else{
                st=mid+1;
            }

        }

        
        int low=binarysearch(nums,target,0,brk-1);
    
        int high=binarysearch(nums,target,brk,nums.length-1);
        return low>=high?low:high;


        
    }
}