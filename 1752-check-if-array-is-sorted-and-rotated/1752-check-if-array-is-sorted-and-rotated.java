class Solution {
    public boolean check(int[] nums) {
        int breakpoint=-1;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]>nums[i+1]){
                breakpoint=i;
                break;
            }
        }
        if(breakpoint==-1){
            return true;
        }
        List<Integer> list=new ArrayList<>();
        for(int i=breakpoint+1;i<nums.length;i++){
            list.add(nums[i]);
        }
        for(int i=0;i<=breakpoint;i++){
            list.add(nums[i]);
        }
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            if(list.get(i)!=nums[i]){
                return false;
            }
        }

        return true;

        
    }
}