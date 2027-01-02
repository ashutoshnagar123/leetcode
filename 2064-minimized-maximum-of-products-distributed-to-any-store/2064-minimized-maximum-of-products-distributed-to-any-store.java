class Solution {
    static boolean isValidAns(int n, int[] quantities, int minValue){
        int quantitiesBox=0;
        for(int i=0; i<quantities.length; i++){
            quantitiesBox += quantities[i]/minValue;
            if(quantities[i] % minValue != 0){
                quantitiesBox++;
            }
        }
        if(quantitiesBox > n){
            return false;
        }
        return true;
    }
    public int minimizedMaximum(int n, int[] quantities) {
        int max=0;
        for(int i=0; i<quantities.length; i++){
            if(max < quantities[i]){
                max = quantities[i];
            }
        }
        int s=1;
        int e=max;
        int ans=-1;

        while(s<=e){
            int mid = s+(e-s)/2;

            if(isValidAns(n,quantities,mid)){
                ans=mid;
                e=mid-1;
            }else{
                s=mid+1;
            }
        }
        return ans;
    }
}