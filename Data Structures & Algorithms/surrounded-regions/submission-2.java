class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        Queue<int[]> queue = new ArrayDeque<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                boolean onBorder = i == 0 || i == m - 1 || j == 0 || j == n - 1;
                if (onBorder && board[i][j] == 'O') {
                    board[i][j] = 'S';
                    queue.offer(new int[] {i, j});
                }
            }
        }

        int[][] dirs = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
        while(!queue.isEmpty()){

            int[] cur = queue.poll();
            
            for(int[] d : dirs){
                int nr = cur[0] + d[0];
                int nc = cur[1] + d[1];

                if(nr >= 0 && nc >= 0 && nr < m && nc < n && board[nr][nc] == 'O'){
                    board[nr][nc] = 'S';
                    queue.offer(new int[]{nr, nc});
                }

            }
        }

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == 'O') board[i][j] = 'X';
                else if (board[i][j] == 'S') board[i][j] = 'O';
            }
        }
    }
}
