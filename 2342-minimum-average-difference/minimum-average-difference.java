class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int ans=0;
        long sum=0;
        long min=Long.MAX_VALUE;
        long left=0;
        for(int num:nums){
            sum+=num;
        }
        for(int i=0;i<n;i++){
            left+=nums[i];
            long dif=Math.abs(left/(i+1)-(sum-left)/Math.max(n-i-1,1));
            if(dif<min){
                min=dif;
                ans=i;
            }
        }
        return ans;
    }
}