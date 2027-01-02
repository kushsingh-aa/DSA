class Solution {
    public int secondHighest(String s) {
        Set<Character> set=new HashSet<>();
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                set.add(c);
            }
        }
        if(set.size()<2){
            return -1;
        }
        List<Character> list=new ArrayList<>(set);
        Collections.sort(list);
        return list.get(list.size()-2)-'0';
    }
}