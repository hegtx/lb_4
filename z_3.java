package lb_4;
import java.util.*;
public class z_3 {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int znach) {
            data = znach;
            left = null;
            right = null;
        }
    }

    public static Node vstavka_v_d(Node koren, int znach) {
        if (koren == null) {
            return new Node(znach);
        }

        if (znach < koren.data) {
            koren.left = vstavka_v_d(koren.left, znach);
        }
        if (znach > koren.data) {
            koren.right = vstavka_v_d(koren.right, znach);
        }
        return koren;
    }

    public static Node sborka_d(int[] znach_d) {
        Node koren = null;

        for (int i = 0; i < znach_d.length; i++) {
            koren = vstavka_v_d(koren, znach_d[i]);
        }

        return koren;
    }

    public static void printTree(Node koren) {
        System.out.println("дерево:");
        System.out.println("        " + koren.data);
        System.out.println("      " + koren.left.data + "   " + koren.right.data);
        System.out.println("    " + koren.left.left.data + "  " + koren.left.right.data +
                " " + koren.right.left.data + "  " + koren.right.right.data);
    }

    public static void main(String[] args) {
        int[] znach_dla_d = {50, 30, 70, 20, 40, 60, 80};
        Node koren = sborka_d(znach_dla_d);
        printTree(koren);
    }
}
