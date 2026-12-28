package LinkedList;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    class Node{
        int key ,value;
        Node next,prev;
        public Node(int key,int value){
            this.key=key;
            this.value = value;
            prev=next=null;
        }
    }

    Node head = new Node(-1,-1);
    Node tail = new Node(-1,-1);

    Map<Integer,Node> map = new HashMap<>();
    int capacity;

    void addNode(Node newNode){
        Node oldNode = head.next;
        head.next = newNode;
        newNode.prev = head;
        newNode.next = oldNode;
        oldNode.prev = newNode;
    }

    void delNode(Node oldNode){
        Node prev = oldNode.prev;
        Node next = oldNode.next;
        prev.next = oldNode.next;
        next.prev = oldNode.prev;
    }

    public LRUCache(int capacity){
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
        
    }

    public int get(int key) {
          if(!map.containsKey(key)){
            return -1;
        }

        Node answerNode = map.get(key);
        int answer = answerNode.value;
        
        //map.remove(key);
        delNode(answerNode);
        addNode(answerNode);

        return answer;
    }
    
    public void put(int key, int value) {
         if(map.containsKey(key)){
            Node node = map.get(key);
            delNode(node);
            map.remove(key);
        }
        if(map.size()==capacity){
            Node node = tail.prev;
            delNode(node);
            map.remove(key);
        }
        Node newNode = new Node(key,value);
        addNode(newNode);
        map.put(key,newNode);
    }
}
