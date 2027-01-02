class Solution {
    private int flowerbloom(int[]bloomDay ,int mid,int k){
        int res=0;
        int count=0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=mid){
                count++;
                if(count>=k){
                    res++;
                    count=0;
                    
                }
            }else{
                count=0;
            }
        }
        
        return res;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int n=bloomDay.length;
        long req=(long)m*k;
        int ans=0;
        if(n<req){
            return -1;
        }
        
        
        int st=Integer.MAX_VALUE;
        int ed=Integer.MIN_VALUE;
        for(int day :bloomDay){
            st=Math.min(st,day);
            ed=Math.max(ed,day);
        
        }
        
        while(st<=ed){
            int mid=st+(ed-st)/2;
            int bloom=flowerbloom(bloomDay,mid,k);
            if(bloom>=m){
                // check for Adjacent 
                // go left
                ans=mid;
                ed=mid-1;
            }else{
                // go right
                st=mid+1;
            }
        }

        return ans;
        
        
    }
}