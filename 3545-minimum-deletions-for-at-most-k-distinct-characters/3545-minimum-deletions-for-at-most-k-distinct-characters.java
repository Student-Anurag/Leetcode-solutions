class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        for(int i=0; i<n; i++) {
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int minDel = 0;
        for(int i=0; i<26-k; i++) {
            minDel += freq[i];
        }
        return minDel;
    }
}