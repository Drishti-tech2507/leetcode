class Solution {
    public int equalPairs(int[][] grid) {
        int g = grid.length; // to know the length of variable grid
        int c = 0;
        for (int  i = 0; i < g; i++)// for rows
        {
            for (int j = 0; j < g; j++)//for columns
            {
                boolean f = true;
                for (int k = 0; k < g; k++)// for comparing rows and columns
                {
                    if (grid[i][k] != grid[k][j])
                    {
                        f = false;
                        break;
                    }
                }
                if (f)
                {
                    c++;
                }
            }
        }
        return c;
    }
}