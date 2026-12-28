class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];
        for(int i=0; i<n; i++) {
            if(lights[i] > 0) {
                int L = Math.max(0, i - lights[i]);
                int R = Math.min(n-1, i + lights[i]);
                diff[L] += 1;
                if(R+1 < n) {
                    diff[R+1] -= 1;
                }
            }
        }
        int cumSum = 0, count = 0;
        for(int i=0; i<n; i++) {
            cumSum += diff[i];
            if(cumSum == 0) {
                count++;    // bulb required at index i+1
                cumSum ++;  // update cumulative sum
                int R = Math.min(i+2, n-1);
                if(R+1 < n) {
                    diff[R+1] -= 1;
                }
            }
        }
        return count;
    }
}