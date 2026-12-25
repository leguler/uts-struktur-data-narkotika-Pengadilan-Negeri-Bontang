package uts.narkotika.struktur;

import java.util.Comparator;

public class BinarySearchTree<T> {

    private static class Node<T> {
        T data;
        Node<T> left, right;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> root;
    private int size;
    private final Comparator<T> comp;

    public BinarySearchTree(Comparator<T> comp) {
        this.comp = comp;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void insert(T value) {
        root = insertRec(root, value);
    }

    private Node<T> insertRec(Node<T> node, T value) {
        if (node == null) {
            size++;
            return new Node<>(value);
        }
        int cmp = comp.compare(value, node.data);
        if (cmp < 0) node.left = insertRec(node.left, value);
        else if (cmp > 0) node.right = insertRec(node.right, value);
        return node;
    }

    public T search(T key) {
        Node<T> curr = root;
        while (curr != null) {
            int cmp = comp.compare(key, curr.data);
            if (cmp == 0) return curr.data;
            curr = cmp < 0 ? curr.left : curr.right;
        }
        return null;
    }

    public void delete(T key) {
        root = deleteRec(root, key);
    }

    private Node<T> deleteRec(Node<T> node, T key) {
        if (node == null) return null;

        int cmp = comp.compare(key, node.data);
        if (cmp < 0) {
            node.left = deleteRec(node.left, key);
        } else if (cmp > 0) {
            node.right = deleteRec(node.right, key);
        } else {
            if (node.left == null) {
                size--;
                return node.right;
            }
            if (node.right == null) {
                size--;
                return node.left;
            }
            Node<T> min = findMin(node.right);
            node.data = min.data;
            node.right = deleteRec(node.right, min.data);
        }
        return node;
    }

    private Node<T> findMin(Node<T> node) {
        while (node.left != null) node = node.left;
        return node;
    }

    public SinglyLinkedList<T> inorder() {
        SinglyLinkedList<T> res = new SinglyLinkedList<>();
        inorderRec(root, res);
        return res;
    }

    private void inorderRec(Node<T> node, SinglyLinkedList<T> res) {
        if (node == null) return;
        inorderRec(node.left, res);
        res.add(node.data);
        inorderRec(node.right, res);
    }

    public SinglyLinkedList<T> preorder() {
        SinglyLinkedList<T> res = new SinglyLinkedList<>();
        preorderRec(root, res);
        return res;
    }

    private void preorderRec(Node<T> node, SinglyLinkedList<T> res) {
        if (node == null) return;
        res.add(node.data);
        preorderRec(node.left, res);
        preorderRec(node.right, res);
    }

    public SinglyLinkedList<T> postorder() {
        SinglyLinkedList<T> res = new SinglyLinkedList<>();
        postorderRec(root, res);
        return res;
    }

    private void postorderRec(Node<T> node, SinglyLinkedList<T> res) {
        if (node == null) return;
        postorderRec(node.left, res);
        postorderRec(node.right, res);
        res.add(node.data);
    }

    public boolean validateInvariant() {
        return check(root, null, null);
    }

    private boolean check(Node<T> node, T min, T max) {
        if (node == null) return true;
        if (min != null && comp.compare(node.data, min) <= 0) return false;
        if (max != null && comp.compare(node.data, max) >= 0) return false;
        return check(node.left, min, node.data) && check(node.right, node.data, max);
    }
}