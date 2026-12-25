package uts.narkotika.struktur;

public class AVLTree<T extends Comparable<T>> {
    private static class Node<T> {
        T key;
        int height;
        Node<T> left, right;

        Node(T key) {
            this.key = key;
            this.height = 1;
        }
    }

    private Node<T> root;

    public void insert(T key) {
        root = insertRec(root, key);
    }

    public boolean search(T key) {
        Node<T> cur = root;
        while (cur != null) {
            int cmp = key.compareTo(cur.key);
            if (cmp == 0) return true;
            cur = cmp < 0 ? cur.left : cur.right;
        }
        return false;
    }

    public int getHeight() {
        return height(root);
    }

    public boolean isBalanced() {
        return isBalancedRec(root);
    }

    private int height(Node<T> n) {
        return n == null ? 0 : n.height;
    }

    private int getBalance(Node<T> n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private Node<T> rightRotate(Node<T> y) {
        Node<T> x = y.left;
        Node<T> t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    private Node<T> leftRotate(Node<T> x) {
        Node<T> y = x.right;
        Node<T> t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }

    private Node<T> insertRec(Node<T> node, T key) {
        if (node == null) return new Node<>(key);

        int cmp = key.compareTo(node.key);
        if (cmp < 0) node.left = insertRec(node.left, key);
        else if (cmp > 0) node.right = insertRec(node.right, key);
        else return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        // LL
        if (balance > 1 && key.compareTo(node.left.key) < 0)
            return rightRotate(node);
        // RR
        if (balance < -1 && key.compareTo(node.right.key) > 0)
            return leftRotate(node);
        // LR
        if (balance > 1 && key.compareTo(node.left.key) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        // RL
        if (balance < -1 && key.compareTo(node.right.key) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    private boolean isBalancedRec(Node<T> node) {
        if (node == null) return true;
        int balance = getBalance(node);
        return Math.abs(balance) <= 1 && isBalancedRec(node.left) && isBalancedRec(node.right);
    }
}