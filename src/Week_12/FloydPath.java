package Week_12;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;

public class FloydPath {

    static final double INF = Double.POSITIVE_INFINITY;

    public static void main(String[] args) {

        In in = new In("input.txt");

        int V = in.readInt();
        int E = in.readInt();

        double[][] dist = new double[V][V];
        int[][] next = new int[V][V];

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {

                if (i == j) {
                    dist[i][j] = 0;
                    next[i][j] = i;
                } else {
                    dist[i][j] = INF;
                    next[i][j] = -1;
                }
            }
        }

        for (int i = 0; i < E; i++) {

            int u = in.readInt();
            int v = in.readInt();
            double w = in.readDouble();

            if (w < dist[u][v]) {
                dist[u][v] = w;
                next[u][v] = v;
            }
        }

        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {

                    if (dist[i][k] != INF &&
                            dist[k][j] != INF) {

                        double newDist =
                                dist[i][k] + dist[k][j];

                        if (newDist < dist[i][j]) {

                            dist[i][j] = newDist;

                            // Lưu đỉnh tiếp theo
                            next[i][j] = next[i][k];
                        }
                    }
                }
            }
        }

        boolean negativeCycle = false;

        for (int i = 0; i < V; i++) {
            if (dist[i][i] < 0) {
                negativeCycle = true;
                break;
            }
        }

        if (negativeCycle) {
            StdOut.println("Graph contains a negative cycle.");
        } else {

            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {

                    StdOut.print(i + " -> " + j + ": ");

                    if (dist[i][j] == INF) {
                        StdOut.println("No path");
                    } else {

                        StdOut.print("Distance = ");
                        StdOut.println(dist[i][j]);

                        StdOut.print("Path: ");

                        int current = i;
                        StdOut.print(current);

                        while (current != j) {
                            current = next[current][j];
                            StdOut.print(" -> " + current);
                        }

                        StdOut.println();
                    }
                }
            }
        }

        in.close();
    }
}

// 5 7
//0 1 3
//0 2 10
//1 2 2
//1 3 5
//2 3 1
//3 4 4
//0 4 20