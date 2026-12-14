package Week_11;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.LinearProbingHashST;

public class Pairs {

    public static void main(String[] args) {

        In in = new In("input.txt");

        int n = in.readInt();
        long k = in.readLong();

        LinearProbingHashST<Long, Boolean> set = new LinearProbingHashST<>();

        long[] a = new long[n];
        int count = 0;

        for (int i = 0; i < n; i++) {

            long x = in.readLong();

            if (!set.contains(x)) {
                set.put(x, true);
                a[count++] = x;
            }
        }

        int result = 0;

        for (int i = 0; i < count; i++) {

            if (set.contains(a[i] + k)) {
                result++;
            }
        }

        StdOut.println(result);

        in.close();
    }
}

// 5 2
//1
//5
//3
//4
//2