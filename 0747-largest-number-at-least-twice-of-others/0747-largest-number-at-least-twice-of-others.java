class Solution {
    public int dominantIndex(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        Arrays.sort(nums);
        int lar=nums[nums.length-1];
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]*2 > lar){
                return -1;
            }
        }

        return map.get(lar);
        
    }
}