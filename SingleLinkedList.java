/*class Node{
    int data;
    Node next;
    public Node(int data){
        this.data=data;
        this.next=null;
    }
}
class SingleLinkedList{
     Node head=null;
    public void insertAtbegin(int newdata){
        Node newNode=new Node(newdata);
        if(head==null){
            head=newNode;
        }else{
            newNode.next=head;
            head=newNode;
        }
    }
    public void display(){
        if(head==null){
            System.out.println("empty LL");
        }else{
            Node temp=head;
            while(temp!=null){
                System.out.println(temp.data);
                temp=temp.next;

            }
        }
    }
    public static void main(String args[]){
        SingleLinkedList sil=new SingleLinkedList();
        sil.insertAtbegin(10);
        sil.insertAtbegin(20);
        sil.insertAtbegin(30);
        sil.insertAtbegin(40);
        sil.display();
    }
}*/

import java.util.Scanner;
class Node{
    int data;
    Node next;
    public Node(int data){
        this.data=data;
        this.next=null;
    }
}
class SingleLinkedList{
     Node head=null;
    public void insertAtbegin(int newdata){
        Node newNode=new Node(newdata);
        if(head==null){
            head=newNode;
        }else{
            newNode.next=head;
            head=newNode;
        }
    }
    public void display(){
        if(head==null){
            System.out.println("empty LL");
        }else{
            Node temp=head;
            while(temp!=null){
                System.out.println(temp.data);
                temp=temp.next;

            }
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        SingleLinkedList sil=new SingleLinkedList();
        int data=sc.nextInt();
        sil.insertAtbegin(data);
        sil.display();
    }
}