class Solution {
    static boolean isValidAns(int[] weights, int days, int minValue){
        int totalweight=0;
        int totaldays=1;
        int n=weights.length;
        for(int i=0; i<n; i++){
            if(totalweight + weights[i] <= minValue){
                totalweight += weights[i];
        }else{
            totaldays++;
            totalweight = weights[i];
        }
        }
        
        return totaldays <= days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int n=weights.length;
        int minValue=0;
        int maxValue=0;
        for(int i=0; i<n; i++){
            maxValue += weights[i];
            if(minValue < weights[i]){
                minValue=weights[i];
            }
        }
        int s=minValue;
        int e=maxValue;
        int ans=-1;

        while(s<=e){
            int mid=s+(e-s)/2;


            if(isValidAns(weights,days,mid)){
                ans=mid;
                e=mid-1;
            }else{
                s=mid+1;
            }
        }
        return ans;
    }
}