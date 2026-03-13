package Linked_List;

class Reverse {
    public Node reverse(Node head){
        Node temp=head; // traverse a linked list
        Node prev=null; // create a prev set to null
        while(temp!=null){
            Node front=temp.next;   // set front temp.next;
            temp.next=prev;         // set prev to temp.next;
            prev=temp;               // prev them to temp
            temp=front;          // temp=front
        }
        return prev;
    }
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.printList(head);
        System.out.println();
        Reverse r = new Reverse();
       head= r.reverse(head);
       head.printList(head);
    }
}
