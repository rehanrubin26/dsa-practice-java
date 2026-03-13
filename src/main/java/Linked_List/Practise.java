package Linked_List;

public class Practise {
    // Reverse a linked list using iterative appraoch
    public Node reverse1(Node head){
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
    // Ques Find middle in linked list
    public Node middle(Node head){
        if(head == null || head.next == null){
            return head;
        }
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;

            slow=slow.next;


        }
        return slow;
    }
    // Ques 3 detect cycle in linked list
    public boolean hascycle(Node head){
        Node slow=head;
        Node fast=head;
        while(slow!=fast){
            slow=slow.next;
            fast=fast.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
           Node head=new Node(1);
           head.next=new Node(2);
           head.next.next=new Node(3);
           head.next.next.next=new Node(4);
           head.next.next.next.next=new Node(1);
           Practise p=new Practise();
           boolean ans=p.hascycle(head);
        System.out.println(ans
        );




    }
}
