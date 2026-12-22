class Solution {
    public int minDeletion(String s, int k) {
        HashSet<Character> set=new HashSet<>();
        int[] freq=new int[26];
        for(char c:s.toCharArray()){
            set.add(c);
            freq[c-'a']++;
        }
        if(set.size()<=k) return 0;
        List<Integer> cnt=new ArrayList<>();
        for(char c:set){
            cnt.add(freq[c-'a']);
        }
        Collections.sort(cnt);
        int ans=0;
        for(int i=0;i<set.size()-k;i++){
            ans+=cnt.get(i);
        }
        return ans;
    }
}