class Solution {
    public int shortestPath(int[][] grid, int k) {
       int m = grid.length;
       int n = grid[0].length;

       if(k >= m + n - 2){
        return m + n - 2;
       } 

       Queue<int[]> q = new LinkedList<>();
       boolean[][][] visited = new boolean[m][n][k + 1];

       q.offer(new int[]{0, 0, k});
       visited[0][0][k] = true;

       int[][] dir = {
        {0, 1},
        {0, -1},
        {1, 0},
        {-1, 0}
       };

       int steps = 0;

       while(!q.isEmpty()){

        int size = q.size();

        for(int i = 0; i < size; i++){
            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];
            int remaining = curr[2];

            if(r == m - 1 && c == n - 1){
                return steps;
            }
            for(int[] d : dir){
                int nr = r + d[0];
                int nc = c + d[1];

                if(nr >= 0 && nr < m && nc >= 0 && nc < n){
                    int newK = remaining - grid[nr][nc];

                    if(newK >= 0 && !visited[nr][nc][newK]){
                        visited[nr][nc][newK] = true;

                        q.offer(new int[]{
                            nr, nc, newK
                        });
                    }
                }
            }
        }
        steps++;
       }
       return -1;
    }
}