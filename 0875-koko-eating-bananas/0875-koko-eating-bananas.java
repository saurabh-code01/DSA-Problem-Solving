class Solution {
    private long estimatehr(int[] piles,int mid){
        long res=0;
        for(int pile:piles){
            if(mid>=pile){
                res+=1;
            }else {
                res+=pile/mid;
                if(pile%mid>0){
                    res+=1;
                }
                
            }

        }
        return res;
    }
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int st=1,ed=piles[piles.length-1];
        int ans=0;
        while(st<=ed){
            int mid=st+(ed-st)/2;
            long val=estimatehr(piles,mid);
            if(val<=h){
                ans=mid;
                ed=mid-1; // go right
            }
            else{
                // go left
                st=mid+1;
                
            }
            
        }
        
        return ans;

        
    }
}