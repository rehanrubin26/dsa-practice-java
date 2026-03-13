package Hashing_Java;

import java.util.LinkedList;

public class MapDemo {


    }

 class HashMa<K,V>{
    class Node{
        Node next;
        K key;
        V value;
        public Node(K key,V value){
            this.key = key;
            this.value = value;

        }

        LinkedList<Node > hash[];
        private int element;
        private int tablesize;
        private int capacity;

        void HashMa(){
            this.tablesize = 16;
            this.capacity = (int) 0.75;
            hash = new LinkedList[tablesize];


        }
        public void initialize(){
            for(int i=0;i<tablesize;i++){
                hash[i]=new LinkedList<>();

            }
        }
    }
    public void put(K key,V value){

    }
}