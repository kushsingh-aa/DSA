class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int dp0=0,dp1=0;
        for(int i=0;i<t.length();i++){
            char c=t.charAt(i);
            if(dp1<n){
                if(s.charAt(dp1)==c){
                    dp1++;
                }
            }
            if(dp0<n){
                dp1=Math.max(dp1,dp0+1);
                if(s.charAt(dp0)==c){
                    dp0++;
                }
            }
        }
        return dp1==n;
    }
}