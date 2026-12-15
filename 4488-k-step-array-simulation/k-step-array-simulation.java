class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        int[] temp=new int[n];
        for(int i=0;i<k;i++){
            for(int j=0;j<n;j++){
                temp[j]=nums[j];
                if(j>0 && nums[j]>nums[j-1]) temp[j]++;
                if(j<n-1 && nums[j]<=nums[j+1]) temp[j]--;
            }
            for(int j=0;j<n;j++){
                nums[j]=temp[j];
            }
        }
        return nums;
    }
}