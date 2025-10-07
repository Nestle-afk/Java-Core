import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class MyLinkedListTest {
    private MyLinkedList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new MyLinkedList<>();
    }

    @Test
    void testDefaultConstructor() {
        assertNotNull(list);
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void testEmptyList() {
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
        assertThrows(NoSuchElementException.class, () -> list.getFirst());
        assertThrows(NoSuchElementException.class, () -> list.getLast());
    }

    @Test
    void testAddFirst() {
        list.addFirst(1);
        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
        assertEquals(1, list.getFirst());
        assertEquals(1, list.getLast());

        list.addFirst(2);
        assertEquals(2, list.size());
        assertEquals(2, list.getFirst());
        assertEquals(1, list.getLast());
    }

    @Test
    void testAddLast() {
        list.addLast(1);
        assertEquals(1, list.size());
        assertEquals(1, list.getFirst());
        assertEquals(1, list.getLast());

        list.addLast(2);
        assertEquals(2, list.size());
        assertEquals(1, list.getFirst());
        assertEquals(2, list.getLast());
    }

    @Test
    void testAddNullElement() {
        assertThrows(NullPointerException.class, () -> list.addFirst(null));
        assertThrows(NullPointerException.class, () -> list.addLast(null));
        assertThrows(NullPointerException.class, () -> list.add(0, null));
    }

    @Test
    void testAddAtIndex() {
        list.add(0, 1); // addFirst
        list.add(1, 3); // addLast
        list.add(1, 2); // add in middle

        assertEquals(3, list.size());
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
    }

    @Test
    void testAddAtIndexInvalid() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(1, 1));
    }

    @Test
    void testGet() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);

        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
    }

    @Test
    void testGetInvalidIndex() {
        list.addLast(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }

    @Test
    void testRemoveFirst() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);

        assertEquals(1, list.removeFirst());
        assertEquals(2, list.size());
        assertEquals(2, list.getFirst());

        assertEquals(2, list.removeFirst());
        assertEquals(1, list.size());
        assertEquals(3, list.getFirst());

        assertEquals(3, list.removeFirst());
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void testRemoveFirstEmptyList() {
        assertThrows(NoSuchElementException.class, () -> list.removeFirst());
    }

    @Test
    void testRemoveLast() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);

        assertEquals(3, list.removeLast());
        assertEquals(2, list.size());
        assertEquals(2, list.getLast());

        assertEquals(2, list.removeLast());
        assertEquals(1, list.size());
        assertEquals(1, list.getLast());

        assertEquals(1, list.removeLast());
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void testRemoveLastEmptyList() {
        assertThrows(NoSuchElementException.class, () -> list.removeLast());
    }

    @Test
    void testRemoveAtIndex() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);

        // Remove from middle
        assertEquals(2, list.remove(1));
        assertEquals(3, list.size());
        assertEquals(1, list.get(0));
        assertEquals(3, list.get(1));
        assertEquals(4, list.get(2));

        // Remove first using index
        assertEquals(1, list.remove(0));
        assertEquals(2, list.size());

        // Remove last using index
        assertEquals(4, list.remove(1));
        assertEquals(1, list.size());
    }

    @Test
    void testRemoveAtIndexInvalid() {
        list.addLast(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
    }

    @Test
    void testComplexOperations() {
        // Mixed operations test
        list.addFirst(2);
        list.addLast(4);
        list.add(1, 3);
        list.addFirst(1);

        assertEquals(4, list.size());
        assertEquals("[1, 2, 3, 4]", list.toString());

        list.remove(2); // remove 3
        list.removeFirst(); // remove 1
        list.removeLast(); // remove 4

        assertEquals(1, list.size());
        assertEquals(2, list.getFirst());
        assertEquals(2, list.getLast());
    }

    @Test
    void testSingleElementOperations() {
        list.addFirst(1);
        assertEquals(1, list.size());
        assertEquals(1, list.getFirst());
        assertEquals(1, list.getLast());

        assertEquals(1, list.removeFirst());
        assertEquals(0, list.size());

        list.addLast(2);
        assertEquals(1, list.size());
        assertEquals(2, list.removeLast());
        assertEquals(0, list.size());
    }

    @Test
    void testStringElements() {
        MyLinkedList<String> stringList = new MyLinkedList<>();
        stringList.addFirst("world");
        stringList.addFirst("hello");
        stringList.addLast("!");

        assertEquals(3, stringList.size());
        assertEquals("hello", stringList.getFirst());
        assertEquals("!", stringList.getLast());
        assertEquals("world", stringList.get(1));
    }

    @Test
    void testEquals() {
        MyLinkedList<Integer> list1 = new MyLinkedList<>();
        list1.addLast(1);
        list1.addLast(2);
        list1.addLast(3);

        MyLinkedList<Integer> list2 = new MyLinkedList<>();
        list2.addLast(1);
        list2.addLast(2);
        list2.addLast(3);

        MyLinkedList<Integer> list3 = new MyLinkedList<>();
        list3.addLast(1);
        list3.addLast(2);

        assertEquals(list1, list2);
        assertNotEquals(list1, list3);
    }

    @Test
    void testToString() {
        assertEquals("[]", list.toString());

        list.addLast(1);
        assertEquals("[1]", list.toString());

        list.addLast(2);
        list.addLast(3);
        assertEquals("[1, 2, 3]", list.toString());
    }
}