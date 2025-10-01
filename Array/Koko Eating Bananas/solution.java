class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int s=1;
        int e=Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++){
            if(e<piles[i]){
                e=piles[i];
            }
        }
        int ans=e;
        while (s<=e){
            int mid = s+(e-s)/2;
            long k=0l;
            for(int i =0;i<piles.length;i++){
                k += (long)piles[i]/(long)mid;
                if(piles[i]%mid!=0){
                    k++;
                }
            }
            if (k <= h) {
                ans = mid;   
                e = mid - 1;
            } else {
                s = mid + 1; 
            }
        }
        return ans;
    }
}