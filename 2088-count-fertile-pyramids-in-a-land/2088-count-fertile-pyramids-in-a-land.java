class Solution {
    public int countInvertedPyramids(int[][] original) {
        int m = original.length;
        int n = original[0].length;
        int[][] grid = new int[m][];
        for(int i=0; i<m; i++) {
            grid[i] = original[i].clone();
        }
        int res = 0;
        for(int i=1; i<m; i++) {
            for(int j=1; j<n-1; j++) {
                if(grid[i][j] == 1 && grid[i-1][j] >= 1) {
                    grid[i][j] = Math.min(grid[i-1][j-1], grid[i-1][j+1]) + 1;
                    res += grid[i][j] - 1;
                }
            }
        }
        return res;
    }
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int result = countInvertedPyramids(grid);
        int[][] rev = new int[m][];
        for(int i=0; i<m; i++) {
            rev[i] = grid[m - i - 1];
        }
        result += countInvertedPyramids(rev);
        return result;
    }
}