package com.eugene.week1;

import java.util.Objects;

public class MyHashMap <K,V> {
    static final int INITIAL_CAPACITY = 16;
    static final float LOAD_FACTOR = 0.75f;

    private Node<K,V>[] table;
    private int size;

    public MyHashMap() {
        this.table = new Node[INITIAL_CAPACITY];
    }

    public MyHashMap(int initialCapacity) {
        this.table = new Node[initialCapacity];
    }

    public void put(K key, V value) {
        if (size >= table.length * LOAD_FACTOR) {
            table = resize();
        }

        int keyIndex = getKeyIndex(key);
        if (table[keyIndex] == null) {
            table[keyIndex] = new Node<>(key, value, null);
            size++;
        } else {
            Node<K, V> current = table[keyIndex];
            while (true) {
                if (Objects.equals(key, current.key)) {
                    current.value = value;
                    return;
                }
                if (current.next == null) {
                    current.next = new Node<>(key, value, null);
                    size++;
                    return;
                }
                current = current.next;
            }
        }
    }

    public V get(K key) {
        int keyIndex = getKeyIndex(key);
        Node<K, V> current = table[keyIndex];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public V remove(K key) {
        int keyIndex = getKeyIndex(key);
        Node<K, V> current = table[keyIndex];
        Node<K, V> previous = null;
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                if (previous == null) {
                    table[keyIndex] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    private Node<K, V>[] resize() {
        int newCapacity = table.length * 2;
        Node<K, V>[] newTable = (Node<K, V>[]) new Node[newCapacity];

        for (int i = 0; i < table.length; i++) {
            Node<K, V> current = table[i];
            while (current != null) {
                Node<K, V> next = current.next;
                int newIndex = current.key == null ? 0 : (newCapacity - 1) & current.key.hashCode();
                current.next = newTable[newIndex];
                newTable[newIndex] = current;
                current = next;
            }
        }
        return newTable;
    }

    static class Node<K,V> {
        K key;
        V value;
        Node<K, V> next;

        public Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private int getKeyIndex(K key) {
        if (key == null) {
            return 0;
        }
        return (table.length - 1) & key.hashCode();
    }
}
