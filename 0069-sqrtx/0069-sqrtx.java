class Solution {
    public int mySqrt(int x) {
        if(x==1 || x==0){
            return x;
        }
        int st=0,ed=x;
        int ans=0;
        while(st<=ed){
            int mid=st+(ed-st)/2;
            if((long)mid*mid==x){
                ans=mid;
                break;
            }
            else if((long)mid*mid>x){
                // go left
                ed=mid-1;
                // ceiling value
    
            }else{
                // go right
                st=mid+1;
                // floor value
                ans=mid;
                
            }
        } 
        return ans;
        
    }
}