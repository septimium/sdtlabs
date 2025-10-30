package lab1;

import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;

enum ListType {
    Array,
    LinkedList,
    SyncList
}

interface MyList {
    void add(int element);
    int get(int index);

    static MyList getList(ListType type) {
        return switch (type) {
            case Array -> new MyArrayList();
            case LinkedList -> new MyLinkedList();
            case SyncList -> new MySynchronizedList();
        };
    }
}

class MyArrayList implements MyList {
    private int[] data;
    private int size;
    private static final int INITIAL_CAPACITY = 10;

    public MyArrayList() {
        data = new int[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public void add(int element) {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        data[size++] = element;
    }

    @Override
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return data[index];
    }
}

class MyLinkedList implements MyList {
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public MyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @Override
    public void add(int element) {
        Node newNode = new Node(element);
        if (head == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
        size++;
    }

    @Override
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }
}

class MySynchronizedList implements MyList {
    private final MyList list;
    private final ReentrantLock lock = new ReentrantLock();

    public MySynchronizedList() {
        this.list = new MyArrayList();
    }

    @Override
    public void add(int element) {
        lock.lock();
        try {
            list.add(element);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public int get(int index) {
        lock.lock();
        try {
            return list.get(index);
        } finally {
            lock.unlock();
        }
    }
}

public class FactoryMethodExercise {
    public static void main(String[] args) {
        System.out.println("--- Testing Factory Method ---");

        MyList arrayList = MyList.getList(ListType.Array);
        arrayList.add(5);
        System.out.print("ArrayList element: " + arrayList.get(0) + " | ");

        MyList linkedList = MyList.getList(ListType.LinkedList);
        linkedList.add(7);
        System.out.print("LinkedList element: " + linkedList.get(0) + " | ");

        MyList syncList = MyList.getList(ListType.SyncList);
        syncList.add(9);
        System.out.println("SyncList element: " + syncList.get(0));
    }
}