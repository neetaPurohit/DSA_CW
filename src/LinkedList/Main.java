package LinkedList;

public class Main {
    public static class Node{
        int data;
        //next node's address
        Node next;

        Node(int data){
            this.data = data;
        }

    }
    static void main(String[] args) {
//        Node x = new Node();
//        System.out.println(x.data);

        Node a = new Node(5);
        Node b = new Node(6);
        Node c = new Node(7);
        Node d = new Node(8);
        Node e = new Node(9);
        System.out.println(a.data);
        System.out.println(a.next);
//        link nodes
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        System.out.println(a.next);
        System.out.println(b);
        System.out.println(a.next.data);//b's data//6
        System.out.println(b.next);
        System.out.println(c.next);

//        chaining
        System.out.println(a.next.data);
        System.out.println(a.next.next.data);
        System.out.println(a.next.next.next.data);

        System.out.println(a.next.next.next.next.data);
    }
}
