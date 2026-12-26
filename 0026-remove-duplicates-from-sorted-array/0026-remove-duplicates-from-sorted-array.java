class Solution {
    public int removeDuplicates(int[] nums) {
        Arrays.sort(nums);
        Map<Integer,Integer> map=new TreeMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int idx=0;
        for( int key:map.keySet()){
            nums[idx]=key;
            idx++;
        }
        return map.size();
        
    }
}