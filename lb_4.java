package lb_4;

import java.util.*;

public class lb_4 {

    static class Node {
        int data;
        Node left, right;

        Node(int znach) {
            data = znach;
            left = right = null;
        }
    }

    static void preOrder(Node n, ArrayList<Integer> res) {
        if (n == null){
            return;
        }
        res.add(n.data);
        preOrder(n.left, res);
        preOrder(n.right, res);
    }

    static void inOrder(Node n, ArrayList<Integer> res) {
        if (n == null){
            return;
        }
        inOrder(n.left, res);
        res.add(n.data);
        inOrder(n.right, res);
    }

    static void postOrder(Node n, ArrayList<Integer> res) {
        if (n == null){
            return;
        }
        postOrder(n.left, res);
        postOrder(n.right, res);
        res.add(n.data);
    }

    static ArrayList<ArrayList<Integer>> levelOrder(Node koren) {
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        if (koren == null){
            return res;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(koren);

        while (!q.isEmpty()) {
            int s = q.size();
            ArrayList<Integer> vrem_yroven = new ArrayList<>();
            for (int i = 0; i < s; i++) {
                Node vrem = q.poll();
                vrem_yroven.add(vrem.data);
                if (vrem.left != null){
                    q.add(vrem.left);
                }
                if (vrem.right != null){
                    q.add(vrem.right);
                }
            }
            res.add(vrem_yroven);
        }
        return res;
    }

    static int height(Node koren) {
        if (koren == null){
            return -1;
        }
        int left = height(koren.left);
        int right = height(koren.right);
        return Math.max(left, right) + 1;
    }

    public static void main(String[] args) {
        Node koren = new Node(1);
        koren.left = new Node(2);
        koren.right = new Node(3);
        koren.left.left = new Node(4);
        koren.left.right = new Node(5);

        ArrayList<Integer> preOrderRes = new ArrayList<>();
        preOrder(koren, preOrderRes);
        System.out.println("preOrder: " + preOrderRes);

        ArrayList<Integer> inOrderRes = new ArrayList<>();
        inOrder(koren, inOrderRes);
        System.out.println("inOrder: " + inOrderRes);

        ArrayList<Integer> postOrderRes = new ArrayList<>();
        postOrder(koren, postOrderRes);
        System.out.println("postOrder: " + postOrderRes);

        ArrayList<ArrayList<Integer>> levelOrderRes = levelOrder(koren);
        System.out.println("levelOrder: " + levelOrderRes);

        int treeHeight = height(koren);
        System.out.println("height: " + treeHeight);
    }
}