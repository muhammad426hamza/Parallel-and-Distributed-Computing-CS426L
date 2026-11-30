import java.util.Scanner;
 
public class Q4_09 {
    static class Node {
        int data;
        Node next;
 
        Node(int value) {
            data = value;
            next = null;
        }
    }
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter number of nodes: ");
        int n = input.nextInt();
 
        Node head = null;
        Node tail = null;
 
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value: ");
            int value = input.nextInt();
            Node newNode = new Node(value);
 
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
 
        Node previous = null;
        Node current = head;
 
        while (current != null) {
            Node nextNode = current.next;
            current.next = previous;
            previous = current;
            current = nextNode;
        }
 
        head = previous;
 
        System.out.print("Reversed linked list: ");
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) {
                System.out.print(" -> ");
            }
            temp = temp.next;
        }

        input.close();
    }
}