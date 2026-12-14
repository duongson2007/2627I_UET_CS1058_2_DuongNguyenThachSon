package Week_11;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;

import java.util.TreeSet;

public class FindRunningMedian {

    static class Entry implements Comparable<Entry> {
        int value;
        int index;

        Entry(int value, int index) {
            this.value = value;
            this.index = index;
        }

        @Override
        public int compareTo(Entry other) {
            if (this.value != other.value) {
                return Integer.compare(this.value, other.value);
            }
            return Integer.compare(this.index, other.index);
        }
    }

    public static void main(String[] args) {

        In in = new In("input.txt");

        int n = in.readInt();

        TreeSet<Entry> lower = new TreeSet<>();
        TreeSet<Entry> upper = new TreeSet<>();

        for (int i = 0; i < n; i++) {

            int x = in.readInt();
            Entry current = new Entry(x, i);

            if (lower.isEmpty() ||
                    current.compareTo(lower.last()) <= 0) {
                lower.add(current);
            } else {
                upper.add(current);
            }

            if (lower.size() > upper.size() + 1) {
                upper.add(lower.pollLast());
            } else if (upper.size() > lower.size()) {
                lower.add(upper.pollFirst());
            }

            double median;

            if (lower.size() == upper.size()) {
                median = ((double) lower.last().value
                        + upper.first().value) / 2.0;
            } else {
                median = lower.last().value;
            }

            StdOut.printf("%.1f%n", median);
        }

        in.close();
    }
}

// 6
//12
//4
//5
//3
//8
//7