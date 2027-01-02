class Solution {
    public int secondHighest(String s) {
        Set<Integer> hs = new TreeSet<>(Comparator.reverseOrder());
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                String tmp = c+"";
                hs.add(Integer.valueOf(tmp));
            }
        }
        if(hs.size()<=1) return -1;
        ArrayList<Integer> arr = new ArrayList<>();
        for(int a : hs){
            arr.add(a);
        }
        return arr.get(1);
        
    }
}
