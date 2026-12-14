package Week_7;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class W7_25020348 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            return;
        }

        int N = scanner.nextInt();

        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> minPQ = new PriorityQueue<>();

        for (int i = 0; i < N; i++) {
            int val = scanner.nextInt();

            maxPQ.add(val);

            minPQ.add(maxPQ.poll());

            if (maxPQ.size() < minPQ.size()) {
                maxPQ.add(minPQ.poll());
            }

            if (maxPQ.size() > minPQ.size()) {
                System.out.printf("%.1f\n", (double) maxPQ.peek());
            } else {
                System.out.printf("%.1f\n", (maxPQ.peek() + minPQ.peek()) / 2.0);
            }
        }

        scanner.close();
    }
}