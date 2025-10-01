class Solution {
    public int search(int[] a, int n) {
        int s =0 , mid;
        int e = a.length-1;
        while(s<=e){
            mid = s+(e-s)/2;
            if(a[mid]==n){
                return mid;
            }
            if(a[mid]>=a[0]){
                if(n<a[mid] && n>=a[0]){
                    e=mid-1;
                }
                else{
                    s=mid+1;
                }
            }
            else{
                if(n > a[mid] && n <= a[e]){
                    s = mid+1;
                }
                else{
                    e = mid-1;
                }
            }
        }
        return -1;
    }
}
