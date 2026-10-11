package Week_5;

import edu.princeton.cs.algs4.In;

public class MergeSort {

    public static void merge(int[] a, int[] aux, int lo, int mid, int hi) {
        //for(int i =  lo; i <= hi; i++) aux[i] = a[i];
        if (hi + 1 - lo >= 0) System.arraycopy(a, lo, aux, lo, hi + 1 - lo);

        int i = lo, j = mid + 1;
        for(int k = lo; k <= hi; k++) {
            if(i > mid) a[k] = aux[j++];
            else if(j > hi) a[k] = aux[i++];
            else if(aux[j] < aux[i]) a[k] = aux[j++];
            else a[k] = aux[i++];
        }
    }

    public static void sort(int[] a, int[] aux, int lo, int hi) {
        if(hi <= lo) return;
        int mid = lo + (hi - lo) / 2;
        sort(a, aux, lo, mid);
        sort(a, aux, mid + 1, hi);
        merge(a, aux, lo, mid, hi);
    }

    public static void sort(int[] a) {
        int[] aux = new int[a.length];
        sort(a, aux, 0, a.length - 1);
    }

    public static void main(String[] args) {
        In in = new In("input.txt");
        int[] a = in.readAllInts();

        long start = System.nanoTime();
        sort(a);
        long end = System.nanoTime();

        System.out.println(end - start);
    }
}

// Loại 1: Random

// 15 3 8 1 9 4 12 7 2 10
// 28600

// 42 17 89 3 65 21 98 12 54 33 76 9 81 45 28 90 11 67 38 72 5 99 23 61 14 83 49 31 70 16
// 41300

// 105 48 312 87 901 24 654 112 43 789 230 56 812 34 67 945 123 567 890 234 678 912 345 12 78 456 89 23 601 32 741 85 19 98 502
// 98300

// 19 82 43 7 91 35 64 28 88 12 53 76 4 99 31 60 25 84 47 10 73 58 22 95 16 69 37 81 50 2 86 41 65 29 93 14 57 38 70 24
// 81500

// 152 83 419 27 604 931 18 745 312 89 634 251 907 43 826 135 579 240 813 67 492 318 954 126 781 435 69 820 347 195 628 471 903 58 264 819 372 146 759 283 614 95 438 802 167 529 384 710 29 643
// 65200

// Tính trung bình: 62980

// Loại 2: Xếp xuôi

// 1 2 3 4 5 6 7 8 9 10
// 17800

// 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25
// 40100

// 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25 26 27 28 29 30 31 32 33 34 35 36 37 38 39 40
// 56100

// Tính trung bình: 38000

// Loại 3: Xếp ngược

// 10 9 8 7 6 5 4 3 2 1
// 25900

// 25 24 23 22 21 20 19 18 17 16 15 14 13 12 11 10 9 8 7 6 5 4 3 2 1
// 38100

// 40 39 38 37 36 35 34 33 32 31 30 29 28 27 26 25 24 23 22 21 20 19 18 17 16 15 14 13 12 11 10 9 8 7 6 5 4 3 2 1
// 42600

// Tính trung bình: 35533

// Loại 4: Dãy các số bằng nhau

// 7 7 7 7 7 7 7 7 7 7
// 37700

