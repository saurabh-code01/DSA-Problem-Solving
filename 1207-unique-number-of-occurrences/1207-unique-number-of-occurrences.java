class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        if(arr.length==1){
            return true;
        }
        Map<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        
        HashSet<Integer>set=new HashSet<>();
        for(int key:map.keySet()){
            set.add(map.get(key));
        }

        for(int key:map.keySet()){
            if(set.contains(map.get(key))){
                set.remove(map.get(key));

            }else{
                return false;
            }
        }

        return true;

        
    }
}