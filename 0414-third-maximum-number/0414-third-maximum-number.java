class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        Map<Integer,Integer> map=new HashMap<>();
        int seq=1;
        for(int i=nums.length-1;i>=0;i--){
            if(map.containsValue(nums[i])){
                continue;
            }
            else{
                map.put(seq,nums[i]);
                seq++;
            }    
        }

        if(map.containsKey(3)){
            return map.get(3);
        }
        return map.get(1);
        
    }
}