class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int res = 3;
        int len = 2;
        // Explore +1 cases in existing arithmetic subarrays
        for(int i=2; i<n; i++) {
            if(nums[i] - nums[i-1] == nums[i-1] - nums[i-2]) {
                len++;
            }
            else len = 2;
            res = Math.max(res, Math.min(len+1, n));
        }
        // Explore merging cases
        for(int i=1; i+1 < n; i++) {
            int gap = nums[i+1] - nums[i-1];
            if(gap % 2 != 0) continue;
            int d = gap / 2;
            if(nums[i] - nums[i-1] == d) continue;
            int left = 1;
            for(int j=i-1; j>=1 && nums[j] - nums[j-1] == d; j--) {
                left++;
            }
            int right = 1;
            for(int j=i+1; j+1<n && nums[j+1] - nums[j] == d; j++) {
                right++;
            }
            res = Math.max(res, left + right + 1);
        }
        return res;
    }
}