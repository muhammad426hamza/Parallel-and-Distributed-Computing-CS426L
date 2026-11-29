import java.util.Scanner;
 
public class Q4_10 {
    static class Node {
        int data;
        Node left;
        Node right;
 
        Node(int value) {
            data = value;
        }
    }
 
    public static Node createTree(Scanner input) {
        System.out.print("Enter node value (-1 for no node): ");
        int value = input.nextInt();
 
        if (value == -1) {
            return null;
        }
 
        Node node = new Node(value);
        System.out.println("Enter left child of " + value);
        node.left = createTree(input);
        System.out.println("Enter right child of " + value);
        node.right = createTree(input);
 
        return node;
    }
 
    public static int fromNode(Node node) {
        if (node == null) {
            return 0;
        }
 
        int leftLength = 0;
        int rightLength = 0;
 
        if (node.left != null && node.left.data == node.data + 1) {
            leftLength = fromNode(node.left);
        }
        if (node.right != null && node.right.data == node.data + 1) {
            rightLength = fromNode(node.right);
        }
 
        if (leftLength > rightLength) {
            return leftLength + 1;
        }
        return rightLength + 1;
    }
 
    public static int longestPath(Node node) {
        if (node == null) {
            return 0;
        }
 
        int currentPath = fromNode(node);
        int leftPath = longestPath(node.left);
        int rightPath = longestPath(node.right);
 
        int largest = currentPath;
        if (leftPath > largest) {
            largest = leftPath;
        }
        if (rightPath > largest) {
            largest = rightPath;
        }
        return largest;
    }
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.println("Build the tree in preorder. Enter -1 for an empty child.");
        Node root = createTree(input);
 
        System.out.println("Length of longest consecutive sequence path: " + longestPath(root));

        input.close();
    }
}