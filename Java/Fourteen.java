class Node{
        int data;
        Node next;
        Node prev;
    Node(int data){
        this.data = data;
        this.next = null;
        this.prev=null;
    }
    }
    class DoubleLinkedList{
        Node head;
        void insertAtEnd(int data){
            Node newNode = new Node(data);
           
            if(head == null){
               
                head =newNode;
                return;
            }
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next=newNode;
            newNode.prev=temp;
        }
        void printForward(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.data+" <-> ");
                temp=temp.next;
            }
            System.out.print("Null");
        }
     }
     public class Fourteen{
        public static void main(String[] args){
            DoubleLinkedList dll = new DoubleLinkedList();
            dll.insertAtEnd(7);
            dll.insertAtEnd(37);
            dll.insertAtEnd(34);
            dll.insertAtEnd(31);
            dll.insertAtEnd(27);
            dll.insertAtEnd(16);
            dll.printForward();


        }
    }