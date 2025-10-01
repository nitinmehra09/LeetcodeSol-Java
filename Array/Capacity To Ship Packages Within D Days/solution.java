class Solution {
    public int shipWithinDays(int[] a, int n) {
        int s = Integer.MIN_VALUE; // for max
        int e = 0, ans = 0; //for sum
        for(int i =0; i<a.length; i++){
            if(s<a[i]){
                s = a[i];
            }
            e += a[i];
        }
        while(e>=s){
            int mid = s + (e-s)/2;
            if(isShipmentPossible(a, mid, n)){
                ans = mid ;
                e = mid -1;
            }
            else{
                s = mid +1;
            }
        }
        return ans;
    }
    public boolean isShipmentPossible(int a[] , int maxCapacity , int d){
        int capacity = 0;
        int day = 1;
        for(int i =0; i<a.length; i++){
            capacity +=a[i];
            if(capacity>maxCapacity){
                day+=1;
                capacity=a[i];
            }
            if(day>d){
                return false;
            }
        }
        return true;
    }
}