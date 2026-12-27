class Solution {
    public int[][] merge(int[][] intervals) {
        // step 1 sorting the 2D arron the basis of 1st element   
        
        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));

        // step 2 creating 
        List<int[]>list=new ArrayList<>();

        // step 3 merging the intervals 
        
        int low=intervals[0][0];
        int high=intervals[0][1];
        for(int[] interval:intervals){
            if(high>=interval[0]){
                high=Math.max(interval[1],high);

            }else{
                list.add(new int[]{low,high});
                low=interval[0];
                high=interval[1];

            }
        }

        list.add(new int[]{low,high});


        return list.toArray(new int[list.size()][]);


        
    }
}