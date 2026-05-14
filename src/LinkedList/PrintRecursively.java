package LinkedList;

public class PrintRecursively {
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

        printRecursively(a);

    }
//    print recursively
    public static void printRecursively(Node head){
//        base condition
        if (head == null){
            return;   //end function
        }
        System.out.println(head.data);
        printRecursively(head.next);
    }

}
