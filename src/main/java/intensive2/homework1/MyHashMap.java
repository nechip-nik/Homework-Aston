package intensive2.homework1;

public class MyHashMap<K,V> {

    private static class Node<K,V>{
        private int hash;
        private K key;
        private V value;
        private Node<K,V> next;
        public Node(int hash, K key, V value, Node<K,V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
    private Node<K,V>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be > 0");
        }
        table = (Node<K,V>[]) new Node[capacity];

    }
    void put(K key, V value) {
        if (key == null) {
            throw new NullPointerException("key must not be null");
        }
        int hash = key.hashCode();
        Node<K,V> node = table[hash % table.length];
        while (node != null) {
            if (hash == node.hash && node.key.equals(key) ) {
                node.value = value;
                return;
            }
            node = node.next;
        }
        table[hash % table.length] = new Node<>(hash, key, value,null);
        size++;

    }
    public V get(K key) {
        if (key == null) {
            throw new NullPointerException("key must not be null");
        }
        int hash = key.hashCode();
        Node<K,V> node = table[hash % table.length];
        while (node != null) {
            if (hash == node.hash && node.key.equals(key) ) {
                return node.value;
            }
            node = node.next;
        }
        return null;
    }
    public void remove(K key) {
        if (key == null) {
            throw new NullPointerException("key must not be null");
        }
        int hash = key.hashCode();
        Node<K,V> node = table[hash % table.length];
        while (node != null) {
            if (hash == node.hash && node.key.equals(key) ) {
                table[hash % table.length] = node.next;
                size--;
                return;
            }
            node = node.next;
        }

    }
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Node<K,V> node : table) {
            if (node != null) {
                sb.append(node.key).append(" -> ").append(node.value).append("\n");
            }
        }
        return sb.toString();
    }

}
