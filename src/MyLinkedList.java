import java.util.NoSuchElementException;

public class MyLinkedList<E> {

    private int size;
    private Node<E> first;
    private Node<E> last;

    public MyLinkedList(){
        size = 0;
        first = null;
        last = null;
    }

    public int size(){
        return size;
    }

    public void addFirst(E data){
        if (data == null) {
            throw new NullPointerException("Element cannot be null");
        }

        Node<E> newNode = new Node<>(data);
        if (this.isEmpty()) {
            first = last = newNode;
        } else {
            newNode.next = first;
            first.prev = newNode;
            first = newNode;
        }
        size++;
    }

    public void addLast(E data){
        if (data == null) {
            throw new NullPointerException("Element cannot be null");
        }

        Node<E> newNode = new Node<>(data);
        if (this.isEmpty()) {
            first = last = newNode;
        } else {
            last.next = newNode;
            newNode.prev = last;
            last = newNode;
        }
        size++;
    }

    public void add (int index, E data){
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (data == null) {
            throw new NullPointerException("Element cannot be null");
        }

        if (index == 0){
            this.addFirst(data);
        } else if (index == size){
            this.addLast(data);
        } else {
            Node<E> current = getNode(index);
            Node<E> newNode = new Node<>(data, current.prev, current);

            current.prev.next = newNode;
            current.prev = newNode;

            size++;
        }
    }

    public E getFirst() {
        if (first == null) {
            throw new NoSuchElementException("List is empty");
        }
        return first.data;
    }

    public E getLast(){
        if (last == null) {
            throw new NoSuchElementException("List is empty");
        }
        return last.data;
    }

    public E get(int index){
        return this.getNode(index).data;
    }

    public E removeFirst(){
        if (first == null) {
            throw new NoSuchElementException("List is empty");
        }
        E removedData = first.data;
        if (first == last) {
            first = last = null;
        } else {
            first = first.next;
            first.prev = null;
        }
        size--;
        return removedData;
    }
    public E removeLast(){
        if (last == null) {
            throw new NoSuchElementException("List is empty");
        }

        E removedData = last.data;
        if (first == last) {
            first = last = null;
        } else {
            last = last.prev;
            last.next = null;
        }
        size--;
        return removedData;
    }
    public E remove(int index){

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (index == 0) {
            return removeFirst();
        } else if (index == size - 1) {
            return removeLast();
        } else {
            Node<E> current = getNode(index);
            E removedData = current.data;

            current.prev.next = current.next;
            current.next.prev = current.prev;

            size--;
            return removedData;
        }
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
}
