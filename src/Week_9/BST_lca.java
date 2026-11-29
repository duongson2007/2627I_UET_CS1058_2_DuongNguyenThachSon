package Week_9;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;

public class BST_lca {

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

    public static Node lca(Node root, int v1, int v2) {
        Node current = root;
        while (current != null) {
            if (v1 < current.data && v2 < current.data) {
                current = current.left;
            } else if (v1 > current.data && v2 > current.data) {
                current = current.right;
            } else {
                return current;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        In in = new In("input.txt");

        if (!in.hasNextChar()) return;
        int n = in.readInt();

        Node root = null;
        for (int i = 0; i < n; i++) {
            int data = in.readInt();
            root = insert(root, data);
        }

        int v1 = in.readInt();
        int v2 = in.readInt();
        in.close();

        Node ancestor = lca(root, v1, v2);
        if (ancestor != null) {
            StdOut.println(ancestor.data);
        } else {
            StdOut.println("Không tìm thấy LCA.");
        }
    }
}