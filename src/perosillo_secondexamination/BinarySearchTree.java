/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perosillo_secondexamination;


public class BinarySearchTree {
    private static class Node {
        String key, orig;
        Node left, right;
        Node(String k, String o) { key = k; orig = o; }
    }

    private Node root;

    public void insert(String k, String o) {
        root = insertRec(root, k, o);
    }

    private Node insertRec(Node n, String k, String o) {
        if (n == null) return new Node(k, o);
        int cmp = k.compareTo(n.key);
        if (cmp < 0)      n.left  = insertRec(n.left,  k, o);
        else if (cmp > 0) n.right = insertRec(n.right, k, o);
        return n;
    }

    public void inorder()   { inorderRec(root); }
    private void inorderRec(Node n) {
        if (n == null) return;
        inorderRec(n.left);
        System.out.println(n.orig);
        inorderRec(n.right);
    }

    public void preorder()  { preorderRec(root); }
    private void preorderRec(Node n) {
        if (n == null) return;
        System.out.println(n.orig);
        preorderRec(n.left);
        preorderRec(n.right);
    }

    public void postorder() { postorderRec(root); }
    private void postorderRec(Node n) {
        if (n == null) return;
        postorderRec(n.left);
        postorderRec(n.right);
        System.out.println(n.orig);
    }
}