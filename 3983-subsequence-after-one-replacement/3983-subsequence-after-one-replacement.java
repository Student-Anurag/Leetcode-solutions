class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[] leftFirstFreeIndex = new int[n];
        Arrays.fill(leftFirstFreeIndex, 100001);
        int j = 0;
        for(int i=0; i<n; i++) {
            while(j<m && s.charAt(i) != t.charAt(j)) {
                j++;
            }
            if(j == m) break;
            leftFirstFreeIndex[i] = j+1;
            j++;
        }
        int[] rightFirstFreeIndex = new int[n];
        Arrays.fill(rightFirstFreeIndex, -1);
        j = m-1;
        for(int i=n-1; i>=0; i--) {
            while(j>=0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }
            if(j < 0) break;
            rightFirstFreeIndex[i] = j-1;
            j--;
        }
        for(int i=0; i<n; i++) {
            int leftFree = (i-1 >= 0) ? leftFirstFreeIndex[i-1] : 0;
            int rightFree = (i+1 < n) ? rightFirstFreeIndex[i+1] : m-1;
            if(leftFree <= rightFree) {
                return true;
            }
        }
        return false;
    }
}