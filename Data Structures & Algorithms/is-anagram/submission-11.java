class Solution {
    public boolean isAnagram(String s, String t) {
        Set<String> set = new HashSet<>();
        if(s.length() == t.length()){
            char[] s1 = s.toCharArray();
            Arrays.sort(s1);
            char[] t1 = t.toCharArray();
            Arrays.sort(t1);
            set.add(String.valueOf(s1));
            if(set.contains(String.valueOf(t1))){
                return true;
            }
        }
        return false;
    }
}
