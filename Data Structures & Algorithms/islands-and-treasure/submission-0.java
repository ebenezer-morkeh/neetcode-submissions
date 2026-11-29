class Solution {
    public void islandsAndTreasure(int[][] grid) {
        // what time and space complexity are you looking for
        // Can the grid have no treasure chest

        // fill -> We need to check if a element can be filled and also heck if we can go a certain
        // way
        //  we need to measure distance from land cell to treasure chest, if the if the element is
        //  -1, if it is we need to go another way

        // we can get the location of all the chests
        // we will than create another loop that adds for each round
        // keep going untill you reach a 0 and then change inf to number of steps
        int INF = 2147483647;
        Queue<int[]> queue = new ArrayDeque<>();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    queue.offer(new int[] {i, j});
                }
            }
        }

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty()) {
            int cur[] = queue.poll();

            for (int[] d : dirs) {
                int nr = cur[0] + d[0];
                int nc = cur[1] + d[1];
                if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length
                    && grid[nr][nc] == INF) {
                    grid[nr][nc] = grid[cur[0]][cur[1]] + 1;
                    queue.offer(new int[] {nr, nc});
                }
            }
        }
    }
}
