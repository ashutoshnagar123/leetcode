class Solution {
    static boolean isValidAnswer(int[] arr, int k, int minHours){
        int bananaCount=0;
        int n=arr.length;
        for(int i=0; i<n; i++){
            bananaCount += Math.ceil((double)arr[i] / minHours);
            if(bananaCount > k){
                    return false;
                }
        
    }
    return true;
    }
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int n=piles.length;
        int s=1;
        int e=piles[n-1];
        int ans=-1;

        while(s<=e){
            int mid=s+(e-s)/2;

            if(isValidAnswer(piles, h, mid)){
                ans=mid;
                e=mid-1;
            }else{
                s=mid+1;
            }
        }
        return ans;
    }
}