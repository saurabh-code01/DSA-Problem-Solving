class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        Set<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int start=0;
        int count=1,max=1;
        for(int key:set){
            if(!set.contains(key-1)){
                start=key+1;
                while(set.contains(start)){
                    count++;
                    start++;
                }
                max=Math.max(max,count);
                count=1;
                
            }
        }
        
        return max;
        
    }
}