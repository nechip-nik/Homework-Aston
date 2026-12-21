package intensive2.homework1;

public class MyHashMap<K, V> {

    private static class Node<K, V> {
        private final int hash;
        private final K key;
        private V value;
        private Node<K, V> next;

        public Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be > 0");
        }
        table = (Node<K, V>[]) new Node[capacity];

    }

    public int getSize() {
        return size;
    }

    public void put(K key, V value) {
        if (key == null) {
            throw new NullPointerException("key must not be null");
        }
        int hash = key.hashCode();
        int idx = Math.floorMod(hash, table.length);
        Node<K, V> node = table[idx];
        while (node != null) {
            if ((hash == node.hash) && ((node.key == key) || node.key.equals(key))) {
                node.value = value;
                return;
            }
            node = node.next;
        }
        table[idx] = new Node<>(hash, key, value, table[idx]);
        size++;
        if (size > table.length * 0.75) {
            resize();
        }

    }

    public V get(K key) {
        if (key == null) {
            throw new NullPointerException("key must not be null");
        }
        int hash = key.hashCode();
        int idx = Math.floorMod(hash, table.length);
        Node<K, V> node = table[idx];
        while (node != null) {
            if ((hash == node.hash) && ((node.key == key) || node.key.equals(key))) {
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
        int idx = Math.floorMod(hash, table.length);
        Node<K, V> prev = null;
        Node<K, V> node = table[idx];
        while (node != null) {
            if ((hash == node.hash) && ((node.key == key) || node.key.equals(key))) {
                if (prev == null) {
                    table[idx] = node.next;
                } else {
                    prev.next = node.next;
                }
                size--;
                return;
            }
            prev = node;
            node = node.next;
        }

    }


    @SuppressWarnings("unchecked")
    void resize() {
        Node<K, V>[] oldTable = table;
        int capacity = oldTable.length * 2;
        Node<K, V>[] newTable = (Node<K, V>[]) new Node[capacity];
        for (Node<K, V> head : oldTable) {
            Node<K, V> cur = head;
            while (cur != null) {
                Node<K, V> next = cur.next;
                int idx = Math.floorMod(cur.hash, newTable.length);
                cur.next = newTable[idx];
                newTable[idx] = cur;
                cur = next;

            }
        }
        table = newTable;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Key:Value\n");
        for (int i = 0; i < table.length; i++) {
            Node<K, V> current = table[i];
            if (current == null) continue;

            while (current != null) {
                sb.append(current.key).append(":").append(current.value);
                if (current.next != null) sb.append(" -> ");
                current = current.next;
            }
            sb.append("\n");
        }
        return sb.toString();
    }

}
