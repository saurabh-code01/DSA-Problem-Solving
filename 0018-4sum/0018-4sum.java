class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        //List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;
        Set<List<Integer>>set=new HashSet<>();
        Map<Long,Integer> map=new HashMap<>();
        for(int i=3;i<n;i++){
            map.put((long)nums[i],i);
        }
        
        for(int i=0;i<n-3;i++){   
            for(int j=i+1;j<n-2;j++){
                for(int k=j+1;k<n-1;k++){
                    long sum=(long)nums[i]+nums[j]+nums[k];
                    if(map.containsKey(target-sum) && k<map.get(target-sum)){
                        List<Integer>list=new ArrayList<>();
                        list.add(nums[i]);
                        list.add(nums[j]);
                        list.add(nums[k]);
                        list.add((int)(target-sum));
                        set.add(list);

                    }
                    
                }
            }
            
        }
        return new ArrayList<>(set);
        


        
    }
}