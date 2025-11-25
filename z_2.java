package lb_4;

public class z_2 {
    static class Node {
        int data;
        Node left, right;

        Node(int znach) {
            data = znach;
            left = right = null;
        }
    }

    public static Node createFullTree() {
        Node koren = new Node(1);
        koren.left = new Node(2);
        koren.right = new Node(3);

        koren.left.left = new Node(4);
        koren.left.right = new Node(5);

        koren.right.left = new Node(6);
        koren.right.right = new Node(7);

        return koren;
    }

    public static boolean isFull(Node koren) {
        if (koren == null) {
            return true;
        }

        if (koren.left == null && koren.right == null) {
            return true;
        }

        if (koren.left != null && koren.right != null) {
            boolean leftchild = isFull(koren.left);
            boolean rightchild = isFull(koren.right);
            return leftchild && rightchild;
        }
        return false;
    }

    public static void main(String[] args) {
        Node fullTree = createFullTree();
        System.out.println("1 проверка, полное ли дерево: " + isFull(fullTree));

        Node notFullTree = new Node(1);
        notFullTree.left = new Node(2);

        System.out.println("2 проверка, полное ли дерево: " + isFull(notFullTree));

        Node singleNode = new Node(1);
        System.out.println("3 проверка, полное ли дерево: " + isFull(singleNode));
    }
}
