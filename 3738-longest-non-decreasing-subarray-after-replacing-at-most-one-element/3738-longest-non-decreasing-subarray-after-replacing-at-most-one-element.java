class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int prevSubLen = 0, result = 1;
        int i = 0;
        while(i < n) {
            int j = i;
            while(j+1 < n && nums[j] <= nums[j+1]) {
                j++;
            }
            int len = j - i + 1;
            result = Math.max(result, Math.min(n, len + 1));
            // Explore merging
            boolean checkLeft = (i-2 >= 0 && nums[i-2] <= nums[i]);
            boolean checkCurr = (i-1 >= 0 && i+1 < n && nums[i-1] <= nums[i+1]);
            if(checkLeft || checkCurr) {
                result = Math.max(result, prevSubLen + len);
            }
            prevSubLen = len;
            i = j+1;
        }
        return result;
    }
}