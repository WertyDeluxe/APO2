package org.felipe.pruebaoregon.model;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedList<T> implements Iterable<T> {

    private Node<T> head;
    private int size;

    public LinkedList() {
        head = null;
        size = 0;
    }

    public int size() { return size; }

    public boolean isEmpty() { return size == 0; }

    public void addFirst(T data) {
        Node<T> node = new Node<>(data);
        node.setNext(head);
        head = node;
        size++;
    }

    public void addLast(T data) {
        Node<T> node = new Node<>(data);
        if (head == null) {
            head = node;
        } else {
            Node<T> current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(node);
        }
        size++;
    }

    public boolean removeFirstOccurrence(T data) {
        if (head == null) return false;

        if (head.getData().equals(data)) {
            head = head.getNext();
            size--;
            return true;
        }

        Node<T> prev = head;
        Node<T> current = head.getNext();

        while (current != null) {
            if (current.getData().equals(data)) {
                prev.setNext(current.getNext());
                size--;
                return true;
            }
            prev = current;
            current = current.getNext();
        }
        return false;
    }

    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node<T> current = head;
        int i = 0;
        while (i < index) {
            current = current.getNext();
            i++;
        }
        return current.getData();
    }

    public void clear() {
        head = null;
        size = 0;
    }

    public void sort(Comparator<T> comparator) {
        if (head == null || head.getNext() == null) return;

        Node<T> sorted = null;

        while (head != null) {
            Node<T> current = head;
            head = head.getNext();
            current.setNext(null);

            if (sorted == null || comparator.compare(current.getData(), sorted.getData()) <= 0) {
                current.setNext(sorted);
                sorted = current;
            } else {
                Node<T> temp = sorted;
                while (temp.getNext() != null &&
                        comparator.compare(current.getData(), temp.getNext().getData()) > 0) {
                    temp = temp.getNext();
                }
                current.setNext(temp.getNext());
                temp.setNext(current);
            }
        }

        head = sorted;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() { return current != null; }

            @Override
            public T next() {
                if (current == null) throw new NoSuchElementException();
                T data = current.getData();
                current = current.getNext();
                return data;
            }
        };
    }
}
