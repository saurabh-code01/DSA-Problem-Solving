class Solution {
    public int[] twoSum(int[] nums, int target) {
        /*int[] ans=new int[2];
        Map<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        Arrays.sort(nums);
        int k1=0,k2=0;
        left=0,right=nums.length-1;
        while(left<right){
            if(nums[left]+nums[right]>target){
                right--;
            }
            else if(nums[left]+nums[right]<target){
                left++;
            }
            else{
                k1=nums[left];
                k2=nums[right];
                break;
            }
        }
        ans[0]=map.get(k1);
        ans[1]=map.get(k2);
        return ans;*/

        int[] ans=new int[2];
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    ans[0]=i;
                    ans[1]=j;
                }
            }
        }
        return ans;
        
    }
}