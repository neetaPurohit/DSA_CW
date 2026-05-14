package LinkedList;

public class ReverseLLUsingRecursion {
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }
    static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(6);
        Node c = new Node(7);
        Node d = new Node(58);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = null;
        reverseLL(a);
    }
    public static void reverseLL(Node head){
//        base case
        if (head == null){
            return;
        }
        reverseLL(head.next);
        System.out.print(head.data + " ");
    }
}
