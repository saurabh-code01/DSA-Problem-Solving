class Solution {
    public int subarraySum(int[] nums, int k) {
        if(nums.length==1){
            if(nums[0]==k){
                return 1;
            }
            return 0;
        }


        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1); //in case 1st elemnt of nums is equal to k 

        // itereting for currentsum and adding prefix in map 
        int  currsum=0;
        int count=0;
        for(int num:nums){
            currsum+=num;
            if(map.containsKey(currsum-k)){
                count+=map.get(currsum-k);
            }
            map.put(currsum,map.getOrDefault(currsum,0)+1);
        }

        return count;




        
    }
}