package com.innowise.customlinkedlist;
public class MyLinkedList<E> {

    private static class Node<E> {
        private final E data;
        private Node<E> next;
        private Node<E> prev;

        Node(E data) {
            this.data = data;
        }
    }

    private int size;
    private Node<E> first;
    private Node<E> last;

    public MyLinkedList() {
        size = 0;
        first = null;
        last = null;
    }

    public int size() {
        return size;
    }

    public void addFirst(E data) {
        add(0, data);
    }

    public void addLast(E data) {
        add(size, data);
    }

    public void add(int index, E data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node<E> newNode = new Node<>(data);
        if (this.isEmpty()) {
            first = last = newNode;
        } else if (index == 0) {
            newNode.next = first;
            first.prev = newNode;
            first = first.prev;
        } else if (index == size) {
            newNode.prev = last;
            last.next = newNode;
            last = last.next;
        } else {
            Node<E> current = getNode(index);
            newNode.prev = current.prev;
            newNode.next = current;

            current.prev.next = newNode;
            current.prev = newNode;
        }
        size++;
    }

    public E getFirst() {
        return first.data;
    }

    public E getLast() {
        return last.data;
    }

    public E get(int index) {
        return this.getNode(index).data;
    }

    public E removeFirst() {
        return remove(0);
    }

    public E removeLast() {
        return remove(size - 1);
    }

    public E remove(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        Node<E> current = getNode(index);
        E removedData;

        if (index == 0) {
            removedData = first.data;
            first = first.next;
            first.prev = null;
        } else if (index == size - 1) {
            removedData = last.data;
            last = last.prev;
            last.next = null;
        } else {
            removedData = current.data;
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }
        size--;
        return removedData;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private Node<E> getNode(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node<E> current;
        if (index < size / 2) {
            current = first;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = last;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> current = first;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        MyLinkedList<?> that = (MyLinkedList<?>) obj;
        if (this.size != that.size) return false;

        Node<E> currentThis = this.first;
        Node<?> currentThat = that.first;

        while (currentThis != null && currentThat != null) {
            if (!currentThis.data.equals(currentThat.data)) {
                return false;
            }
            currentThis = currentThis.next;
            currentThat = currentThat.next;
        }

        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;
        Node<E> current = first;
        while (current != null) {
            result = 31 * result + (current.data == null ? 0 : current.data.hashCode());
            current = current.next;
        }
        return result;
    }
}
