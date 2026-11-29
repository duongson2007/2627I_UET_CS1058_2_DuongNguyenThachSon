package Week_10;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

public class MaxMinDivideConquer {

    static class Result {
        int min, max;
        Result(int min, int max) {
            this.min = min;
            this.max = max;
        }
    }

    static Result findMaxMin(int[] a, int lo, int hi) {
        if (lo == hi) {
            return new Result(a[lo], a[lo]);
        }

        if (hi == lo + 1) {
            if (a[lo] < a[hi]) return new Result(a[lo], a[hi]);
            else               return new Result(a[hi], a[lo]);
        }

        int mid = lo + (hi - lo) / 2;

        Result left  = findMaxMin(a, lo, mid);
        Result right = findMaxMin(a, mid + 1, hi);

        return new Result(Math.min(left.min, right.min), Math.max(left.max, right.max));
    }

    public static void main(String[] args) {
        In in = new In("input.txt");

        if (!in.hasNextChar()) return;
        int n = in.readInt();

        int[] a = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            a[i] = in.readInt();
        }

        Result r = findMaxMin(a, 0, n - 1);

        StdOut.println("Min = " + r.min);
        StdOut.println("Max = " + r.max);
    }
}