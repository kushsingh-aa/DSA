class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n=limits.length;
        int ans=0;
        int[] freq=new int[26];
        for(char c:word.toCharArray()){
            freq[c-'a']++;
        }
        for(int i=0;i<n;i++){
            int c=chars.charAt(i);
            int l=limits[i];
            if(freq[c-'a']<=l){
                ans+=freq[c-'a'];
            }else{
                ans+=l;
            }
        }
        return ans;
    }
}