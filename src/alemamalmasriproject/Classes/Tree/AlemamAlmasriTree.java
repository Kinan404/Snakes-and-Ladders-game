/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alemamalmasriproject.Classes.Tree;

import alemamalmasriproject.Classes.Generalclasses.AlemamAlmasriPlayer;

/**
 *
 * @author Administrator
 */
public class AlemamAlmasriTree {

    public AlemamAlmasriNode root;
    public String name;

    public AlemamAlmasriTree() {
        root = null;
    }

    public AlemamAlmasriNode insert(AlemamAlmasriNode r, String name, String level, int score) {
        if (r == null) {
            AlemamAlmasriNode n = new AlemamAlmasriNode(name, level, score);
            n.name = name;
            n.level = level;
            n.score = score;
            return n;
        }

        // You can change this to compare by name or level if preferred
        if (score < r.score) {
            r.left = insert(r.left, name, level, score);
        } else {
            r.right = insert(r.right, name, level, score);
        }

        return r;
    }

    public void insert(String name, String level, int score) {
        root = insert(root, name, level, score);
    }

    public String inorder(AlemamAlmasriNode r) {
        if (r == null) {
            return "";
        }

        String left = inorder(r.left);
        String current = r.score + " (" + r.level + "), ";
        String right = inorder(r.right);

        return left + current + right;
    }

    public int findMin(AlemamAlmasriNode root) {
        if (root == null) {
            return 0; // or throw exception
        }
        while (root.left != null) {
            root = root.left;
        }
        return root.score;
    }

    public int findMax(AlemamAlmasriNode root) {
        if (root == null) {
            return 0; // or throw exception
        }
        while (root.right != null) {
            root = root.right;
        }
        return root.score;
    }

    public void printInOrder(AlemamAlmasriNode node) {
        if (node == null) {
            return;
        }

        printInOrder(node.left);
        System.out.println("Print ::: Name: " + node.name + ", Score: " + node.score + ", Level: " + node.level);
        printInOrder(node.right);
    }

    public void printTree() {
        printInOrder(root);
    }
// For pre order

    public void printPreOrder(AlemamAlmasriNode node) {
        if (node == null) {
            return;
        }

        System.out.println("Print ::: Name: " + node.name + ", Score: " + node.score + ", Level: " + node.level);
        printPreOrder(node.left);
        printPreOrder(node.right);
    }
// For post order

    public void printPostOrder(AlemamAlmasriNode node) {
        if (node == null) {
            return;
        }

        printPostOrder(node.left);
        printPostOrder(node.right);
        System.out.println("Print ::: Name: " + node.name + ", Score: " + node.score + ", Level: " + node.level);
    }

    public void clear(AlemamAlmasriNode node) {
        if (node == null) {
            return;
        }

        clear(node.left);
        clear(node.right);

        node.left = null;
        node.right = null;
        // If needed: node.name = null; node.level = null;
    }

    public void clearTree() {
        clear(root);
        root = null;
    }

    public static void main(String[] args) {
        AlemamAlmasriTree t = new AlemamAlmasriTree();
    }
}
