class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
            long low=nums[i];
            long high=nums[i];
            for(int j=i+1;j<nums.length;j++){
                low=Math.min(low,nums[j]);
                high=Math.max(high,nums[j]);
                sum+=high-low;
            }
        }
        return sum;
    }
}