package Week_9;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.StdOut;

public class BST_Insertion {

    private static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }
        return root;
    }

    public static Iterable<Integer> preOrder(Node root) {
        Queue<Integer> queue = new Queue<>();
        collectPreOrder(root, queue);
        return queue;
    }

    private static void collectPreOrder(Node x, Queue<Integer> queue) {
        if (x == null) return;
        queue.enqueue(x.data);
        collectPreOrder(x.left, queue);
        collectPreOrder(x.right, queue);
    }

    public static void main(String[] args) {
        In in = new In("input.txt");

        if (!in.hasNextChar()) return;

        int n = in.readInt();
        Node root = null;

        for (int i = 0; i < n && !in.isEmpty(); i++) {
            int data = in.readInt();
            root = insert(root, data);
        }

        while (!in.isEmpty()) {
            int extraData = in.readInt();
            root = insert(root, extraData);
        }
        in.close();

        boolean first = true;
        for (int key : preOrder(root)) {
            if (!first) StdOut.print(" ");
            StdOut.print(key);
            first = false;
        }
        StdOut.println();
    }
}