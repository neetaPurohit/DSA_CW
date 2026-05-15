package LinkedList;

public class AddLL {
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }

    public static class linkedList{
        Node head = null;
        Node tail = null;

        void insertAtEnd(int data){

            Node temp = new Node(data);//creates a new node
//            corner case
            if(head == null) {
                head = temp;
            }else {
                tail.next = temp;//store address of temp into tail's next
            }
            tail = temp; //make tail equal to temp now temp is tail
        }
//        insert at head
        void insertAthead(int data){
            Node temp = new Node(data);

//            corner case
            if (head == null){
                head = tail = temp; //head and tail are equal to temp now
            }else {
//                non-empty list
                temp.next = head; //store head in temp
                head = temp; //make temp new head
            }

        }
//        print
            void display(){
            Node temp = head;
            while (temp!=null){
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
                System.out.println();
        }
//        print length of ll
         int length(){
            Node temp = head;
            int count = 0;
            while (temp!=null){
                count++;
                temp = temp.next;
            }
            return count;

        }

    }
    public static void main(String[] args) {
        linkedList ll = new linkedList();
//        insert at end
        ll.insertAtEnd(4);
        ll.insertAtEnd(5);
        ll.insertAtEnd(6);
         ll.display();
        System.out.println("length of LL is: " + ll.length());
        ll.insertAthead(3);
        ll.insertAthead(2);
        ll.insertAthead(1);
        ll.display();
    }
}
