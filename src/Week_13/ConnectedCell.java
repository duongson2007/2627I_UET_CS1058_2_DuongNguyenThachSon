package Week_13;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.StdOut;

public class ConnectedCell {

    private static final int[] DR = { -1, -1, -1,  0, 0,  1, 1, 1 };
    private static final int[] DC = { -1,  0,  1, -1, 1, -1, 0, 1 };

    private static class Cell {
        final int r;
        final int c;

        Cell(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    public static int connectedCell(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        int n = matrix.length;
        int m = matrix[0].length;
        boolean[][] visited = new boolean[n][m];
        int maxRegion = 0;

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (matrix[r][c] == 1 && !visited[r][c]) {
                    int regionSize = bfs(matrix, visited, r, c);
                    if (regionSize > maxRegion) {
                        maxRegion = regionSize;
                    }
                }
            }
        }

        return maxRegion;
    }

    private static int bfs(int[][] matrix, boolean[][] visited, int startR, int startC) {
        int n = matrix.length;
        int m = matrix[0].length;

        Queue<Cell> queue = new Queue<>();
        queue.enqueue(new Cell(startR, startC));
        visited[startR][startC] = true;

        int area = 0;
        while (!queue.isEmpty()) {
            Cell curr = queue.dequeue();
            area++;

            for (int d = 0; d < 8; d++) {
                int nr = curr.r + DR[d];
                int nc = curr.c + DC[d];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m
                        && matrix[nr][nc] == 1 && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    queue.enqueue(new Cell(nr, nc));
                }
            }
        }

        return area;
    }

    public static void main(String[] args) {
        In in = new In("input.txt");

        if (!in.hasNextChar()) return;

        int n = in.readInt();
        int m = in.readInt();
        int[][] matrix = new int[n][m];

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                matrix[r][c] = in.readInt();
            }
        }
        in.close();

        int largestRegion = connectedCell(matrix);
        StdOut.println(largestRegion);
    }
}