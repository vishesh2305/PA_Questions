// 146. LRU Cache
// https://leetcode.com/problems/lru-cache/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-17 21:26:30
// Runtime:    14 ms (beats 87.94%)
// Memory:     58.6 MB (beats 6.06%)
// Topics:     Hash Table, Linked List, Design, Doubly-Linked List

class LRUCache {

    class Node{
        int key;
        int value;
        Node prev;
        Node next;
        Node(int key, int value){
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final HashMap<Integer, Node> map;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node node = map.get(key);
        remove(node);
        insertAfterHead(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node = map.get(key);
            node.value = value;
            remove(node);
            insertAfterHead(node);
            return;
        }

        if(map.size() == capacity){
            Node node = tail.prev;
            remove(node);
            map.remove(node.key);
        }

        Node newnode = new Node(key, value);
        insertAfterHead(newnode);
        map.put(key, newnode);
    }

    private void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertAfterHead(Node node){
        Node nextnode = head.next;
        head.next = node;
        node.prev = head;
        node.next = nextnode;
        nextnode.prev = node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
