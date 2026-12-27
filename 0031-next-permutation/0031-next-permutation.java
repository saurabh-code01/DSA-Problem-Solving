class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int pivot=-1,pidx=-1;
        for(int i=n-1;i>0;i--){        
        //step 1 finding pivot
            if(nums[i]>nums[i-1]){
                pivot=nums[i-1];
                pidx=i-1;
                break;
            }
        }

        if(pivot==-1){
            Arrays.sort(nums);
            return ;
        }

        //step 2 find just greater 
        int rightm=0;
        int rightmidx=0;
        for(int i=n-1;i>pidx;i--){
            if(nums[i]>pivot){
                rightm=nums[i];
                rightmidx=i;
                break;
            }
        }

        // step 3 swapping 
        nums[pidx]=rightm;
        nums[rightmidx]=pivot;

        // step 4 reverse the elements after pidx
        int left=pidx+1;
        int right=n-1;
        int swap=0;
        while(left<right){
            swap=nums[left];
            nums[left]=nums[right];
            nums[right]=swap;
            left++;
            right--;
        }

        return;

    }
}