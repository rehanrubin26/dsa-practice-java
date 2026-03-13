package Linked_List;

class SLL {
    public static void main(String[] args) {
        Node head=new Node(0);
        head.next=new Node(1);
        head.next.next=new Node(2);
       // head.next.next.next=new Node(3);
      //  head.next.next.next.next=new Node(4);
       // head=head.insertAthead(head,300);

        head=head.middle(head);
        System.out.println(head.data);
      //  head.printList(head);


    }
}
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;

    }
    public Node insertAthead(Node head , int data){
        Node newNode=new Node(data);
        if(head==null){
            return newNode;
        }
        newNode.next=head;
        head=newNode;
        return head;
    }
   public void printList(Node head){
        Node curr=head;
        int length=0;
        while(curr!=null){
            System.out.print(curr.data+" ");
            curr=curr.next;
            length++;;

        }


    }
    public int lengths(Node head){
        Node curr=head;
        int length=0;
        while(curr!=null){
            System.out.print(curr.data+" ");
            curr=curr.next;
            length++;;

        }
        return length;


    }
    public Node insertAtEnd(Node head,int data){
        Node newNode=new Node(data);
        Node curr=head;
        while(curr!=null){
            curr=curr.next;
            if(curr.next==null){
                curr.next=newNode;
                break;
            }
            //head=newNode;
        }
        return head;
    }
    public Node insertAtPosition(Node head,int data,int pos){
        Node newNode=new Node(data);
        Node curr=head;
        for(int i=0;i<pos-1;i++){
            curr=curr.next;

        }
        newNode.next=curr.next;
        curr.next=newNode;
        return head;

    }
    public Node deleteHead(Node head){
       head=head.next;
       return head;
    }
    public void deleteAtEnd(Node head){
        Node curr=head;
    while(curr.next.next!=null){
        curr=curr.next;

    }
    curr.next=null;
  //  return head;
    }
    public void deleteAtPosition(Node head,int pos){
        Node curr=head;
        for(int i=0;i<pos-1;i++){
            curr=curr.next;

        }
        curr.next=curr.next.next;

    }
    public boolean search(Node head,int data){
        Node curr=head;
        while(curr.next!=null){

            if(curr.data==data){
                return true;

            }
            curr=curr.next;
        }
        return false;
    }
    public Node middle(Node head){
        Node slow=head;
        Node fast=head;
        while(fast!=null&&fast.next!=null && slow!=null) {
            slow=slow.next;
            fast=fast.next.next;

        }
        return slow;
    }
}