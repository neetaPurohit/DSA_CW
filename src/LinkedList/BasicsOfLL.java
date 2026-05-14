package LinkedList;

public class BasicsOfLL {
//    printing data
    public static void display(Node head){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next; //like temp++
        }
    }

      static class Node{

          int data;
          Node next;

          Node(int Data){
              this.data = Data;
          }

    }

//    recursively printing data
    public static void printRecursively(Node head){
//        base case
        if (head == null){
            return;
        }
        System.out.print(head.data + " ");
        printRecursively(head.next);
    }

//    reverse printing using recursion
    public static void printReverse(Node head){
//        base case
        if (head==null){
            return;
        }
        printReverse(head.next);
        System.out.print(head.data+ " ");
    }

//    length of linked list
    public static int length(Node head){
        int count = 0;
        while (head!=null){
            count++;
            head = head.next;
        }
        return count;
    }

    static void main(String[] args) {
           Node a = new Node(5);
           Node b = new Node(10);
           Node c = new Node(15);
           Node d = new Node(20);
           a.next = b;
           b.next = c;
           c.next = d;

//        System.out.println(a.data);
//        a.next = b;
//        System.out.println(a.next);
//        System.out.println(b);
//        System.out.println(b.data);
//        System.out.println(a.next.data);
        display(a);
        System.out.println();
        printRecursively(a);
        System.out.println();
        printReverse(a);
        System.out.println();
        System.out.println(length(a));
    }
}
