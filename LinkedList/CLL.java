package LinkedList;
public class CLL{
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    class CircularList{
        Node head;
        Node tail;
        void CircularList(){
            this.head = this.tail = null;
        }

        public void addNodeHead(int data){
            Node newNode = new Node(data);
            if(head ==null){
                head=tail=newNode;
                tail.next = head;
            }
            else{
                newNode.next = head;
                head = newNode;
                tail.next = newNode;
            }
        }

         public void addNodeTail(int data){
            Node newNode = new Node(data);
            if(head ==null){
                head=tail=newNode;
                tail.next = head;
            }
            else{
                newNode.next = head;
                tail.next = newNode;
                tail = newNode;
            }
        }
        public void removeAtHead(){
            if(head==null){
                return;
            }
           else if(head==tail){
                head=tail=null;
                return;
            }else{
            Node tempHead= head;
            head = head.next;
            tail.next = head;
            tempHead.next = null;
            }
        }

          public void removeAtTail(){
            if(head==null){
                return;
            }
           else if(head==tail){
                head=tail=null;
                return;
            }else{
            Node tempHead= tail;
            Node prev =head;
            while(prev.next!=tail){
                prev = prev.next;
            }
            tail = prev;
            tail.next = head;
            tempHead.next = null;
            prev=null;
            }
        }

        public void print(){
            Node current = head.next;
            if(head == null){
                return;
            }
             System.out.print(head.data + "==>");
            while(current!=head){
                System.out.print(current.data + "==>");
                current = current.next;
            }
        }

    }
    public static void main(String... args){
        CLL cll = new CLL();
        CircularList cl = cll.new CircularList();
        cl.addNodeHead(0);
        cl.addNodeHead(1);
        cl.addNodeHead(2);
        cl.addNodeHead(3);
        cl.print();
        System.out.println();
        cl.addNodeTail(4);
        cl.addNodeTail(5);
        cl.print();
        System.out.println();
        cl.removeAtHead();
         cl.print();
        System.out.println();
         cl.removeAtTail();
         cl.print();
    }
}