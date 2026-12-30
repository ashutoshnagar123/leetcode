class Solution {
    static boolean isValidSolution(int nums[], int k, int maxLength){
        int subarrayCount=1;
        int subarrayLength=0;

        for(int i=0; i<nums.length; i++){
            if(subarrayLength + nums[i]<=maxLength){
            subarrayLength += nums[i];
            }else{
                subarrayCount++;
                subarrayLength=0;

                if(subarrayCount > k || nums[i] > maxLength){
                    return false;
                }else{
                    subarrayLength += nums[i];
                }
            }
            
        }
        return true;
    }
    public int splitArray(int[] nums, int k) {
        int sum=0;
        for(int i=0; i<nums.length; i++){
            sum = sum + nums[i];
        }
        int s=0; 
        int e=sum;
        int ans=-1;
        while(s<=e){

        int mid = s+(e-s)/2;

        if(isValidSolution(nums, k, mid)){
            ans=mid;
            e=mid-1;
        }else{
            s=mid+1;
        }
        
    }
    return ans;
}
}