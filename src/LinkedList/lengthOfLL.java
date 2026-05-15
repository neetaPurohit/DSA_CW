package LinkedList;

public class lengthOfLL {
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
        Node d = new Node(8);

        a.next = b;
        b.next = c;
        c.next = d;

        System.out.println(length(a));

    }
    public static int length(Node a){
        int count = 0;
        while (a!=null){
            count++;
            a = a.next;
        }
        return count;
    }
}
