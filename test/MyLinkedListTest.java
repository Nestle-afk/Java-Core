import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class MyLinkedListTest {
    private MyLinkedList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new MyLinkedList<>();
    }

    @Test
    @DisplayName("Тест добавления в начало")
    void testAddFirst() {
        list.addFirst(1);
        assertEquals("[1]", list.toString());
        assertEquals(1, list.size());

        list.addFirst(2);
        assertEquals("[2, 1]", list.toString());
        assertEquals(2, list.size());
    }

    @Test
    @DisplayName("Тест добавления в конец")
    void testAddLast() {
        list.addLast(1);
        assertEquals("[1]", list.toString());
        assertEquals(1, list.size());

        list.addLast(2);
        assertEquals("[1, 2]", list.toString());
        assertEquals(2, list.size());
    }

    @Test
    @DisplayName("Тест добавления по индексу")
    void testAddAtIndex() {
        list.add(0, 1); // addFirst
        assertEquals("[1]", list.toString());

        list.add(1, 3); // addLast
        assertEquals("[1, 3]", list.toString());

        list.add(1, 2); // add in middle
        assertEquals("[1, 2, 3]", list.toString());
        assertEquals(3, list.size());
    }

    @Test
    @DisplayName("Тест добавления по невалидному индексу")
    void testAddAtInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(1, 1));
    }

    @Test
    @DisplayName("Тест удаления из начала")
    void testRemoveFirst() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);

        Integer removed = list.removeFirst();
        assertEquals(1, removed);
        assertEquals("[2, 3]", list.toString());
        assertEquals(2, list.size());

        removed = list.removeFirst();
        assertEquals(2, removed);
        assertEquals("[3]", list.toString());
        assertEquals(1, list.size());
    }

    @Test
    @DisplayName("Тест удаления из конца")
    void testRemoveLast() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);

        Integer removed = list.removeLast();
        assertEquals(3, removed);
        assertEquals("[1, 2]", list.toString());
        assertEquals(2, list.size());

        removed = list.removeLast();
        assertEquals(2, removed);
        assertEquals("[1]", list.toString());
        assertEquals(1, list.size());
    }

    @Test
    @DisplayName("Тест удаления по индексу")
    void testRemoveAtIndex() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);

        // Удаление из середины
        Integer removed = list.remove(2);
        assertEquals(3, removed);
        assertEquals("[1, 2, 4]", list.toString());
        assertEquals(3, list.size());

        // Удаление первого элемента по индексу
        removed = list.remove(0);
        assertEquals(1, removed);
        assertEquals("[2, 4]", list.toString());
        assertEquals(2, list.size());

        // Удаление последнего элемента по индексу
        removed = list.remove(1);
        assertEquals(4, removed);
        assertEquals("[2]", list.toString());
        assertEquals(1, list.size());
    }

    @Test
    @DisplayName("Тест удаления по невалидному индексу")
    void testRemoveAtInvalidIndex() {
        list.addLast(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
    }

    @Test
    @DisplayName("Комплексный тест всех операций")
    void testComplexOperations() {
        // Добавление
        list.addFirst(2);
        assertEquals("[2]", list.toString());

        list.addLast(4);
        assertEquals("[2, 4]", list.toString());

        list.add(1, 3);
        assertEquals("[2, 3, 4]", list.toString());

        list.addFirst(1);
        assertEquals("[1, 2, 3, 4]", list.toString());

        // Удаление
        Integer removed = list.remove(2);
        assertEquals(3, removed);
        assertEquals("[1, 2, 4]", list.toString());

        removed = list.removeFirst();
        assertEquals(1, removed);
        assertEquals("[2, 4]", list.toString());

        removed = list.removeLast();
        assertEquals(4, removed);
        assertEquals("[2]", list.toString());

        assertEquals(1, list.size());
    }

    @Test
    @DisplayName("Тест получения элементов")
    void testGetMethods() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);

        assertEquals(1, list.getFirst());
        assertEquals(3, list.getLast());
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
    }

    @Test
    @DisplayName("Тест получения по невалидному индексу")
    void testGetInvalidIndex() {
        list.addLast(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }

    @Test
    @DisplayName("Тест строкового представления")
    void testToString() {
        assertEquals("[]", list.toString());

        list.addLast(1);
        assertEquals("[1]", list.toString());

        list.addLast(2);
        list.addLast(3);
        assertEquals("[1, 2, 3]", list.toString());
    }
}