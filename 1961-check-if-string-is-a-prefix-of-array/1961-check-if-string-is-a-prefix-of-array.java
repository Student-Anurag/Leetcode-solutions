class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        String[] prefix = new String[n];
        prefix[0] = words[0];
        for(int i=1; i<n; i++) {
            prefix[i] = prefix[i-1] + words[i];
        }
        for(int i=0; i<n; i++) {
            if(s.equals(prefix[i])) {
                return true;
            }
        }
        return false;
    }
}