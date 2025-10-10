package com.innowise.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import com.innowise.service.OrderAnalyzer;
import com.innowise.model.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class OrderAnalyzerTest {

    private OrderAnalyzer orderAnalyzer;
    private List<Order> testOrders;

    @BeforeEach
    void setUp() {
        orderAnalyzer = new OrderAnalyzer();
        testOrders = createTestOrders();
    }

    @Test
    void getUniqueCities_shouldReturnUniqueCities() {
        // When
        Set<String> result = orderAnalyzer.getUniqueCities(testOrders);

        // Then
        assertEquals(3, result.size());
        assertTrue(result.contains("New York"));
        assertTrue(result.contains("London"));
        assertTrue(result.contains("Paris"));
        assertFalse(result.contains("Berlin"));
    }

    @Test
    void getUniqueCities_withEmptyList_shouldReturnEmptySet() {
        Set<String> result = orderAnalyzer.getUniqueCities(Collections.emptyList());

        assertTrue(result.isEmpty());
    }

    @Test
    void getTotalIncome_shouldCalculateOnlyDeliveredOrders() {
        double result = orderAnalyzer.getTotalIncome(testOrders);

        assertEquals(4060.0, result, 0.001);
    }

    @Test
    void getTotalIncome_withNoDeliveredOrders_shouldReturnZero() {

        List<Order> cancelledOrders = Arrays.asList(
                createOrderWithStatus(OrderStatus.CANCELLED, 100.0),
                createOrderWithStatus(OrderStatus.CANCELLED, 200.0)
        );


        double result = orderAnalyzer.getTotalIncome(cancelledOrders);


        assertEquals(0.0, result, 0.001);
    }

    @Test
    void getMostPopularProduct_shouldReturnProductWithHighestQuantity() {

        String result = orderAnalyzer.getMostPopularProduct(testOrders);


        assertEquals("Book", result);
    }

    @ParameterizedTest
    @MethodSource("popularProductTestData")
    void getMostPopularProduct_withVariousScenarios_shouldReturnCorrectProduct(
            List<Order> orders, String expectedProduct) {

        String result = orderAnalyzer.getMostPopularProduct(orders);

        assertEquals(expectedProduct, result);
    }

    private static Stream<Arguments> popularProductTestData() {
        return Stream.of(
                Arguments.of(Collections.emptyList(), "No products found"),
                Arguments.of(createSingleProductOrders(), "Laptop"),
                Arguments.of(createTieProductsOrders(), "Tablet")
        );
    }

    @Test
    void getAverageCheck_shouldCalculateOnlyDeliveredOrders() {

        double result = orderAnalyzer.getAverageCheck(testOrders);

        assertEquals(2030.0, result, 0.001);
    }

    @Test
    void getAverageCheck_withNoDeliveredOrders_shouldReturnZero() {

        List<Order> nonDeliveredOrders = Arrays.asList(
                createOrderWithStatus(OrderStatus.NEW, 100.0),
                createOrderWithStatus(OrderStatus.CANCELLED, 200.0)
        );


        double result = orderAnalyzer.getAverageCheck(nonDeliveredOrders);

        assertEquals(0.0, result, 0.001);
    }

    @Test
    void getTopCustomers_shouldReturnCustomersWithMoreThanFiveOrders() {

        List<Order> ordersWithFrequentCustomers = createOrdersWithFrequentCustomers();


        List<String> result = orderAnalyzer.getTopCustomersIDs(ordersWithFrequentCustomers);


        assertEquals(2, result.size());
        assertTrue(result.contains("customer1"));
        assertTrue(result.contains("customer2"));
        assertFalse(result.contains("customer3"));
    }

    @Test
    void getTopCustomers_withNoQualifyingCustomers_shouldReturnEmptyList() {

        List<Order> fewOrders = testOrders;


        List<String> result = orderAnalyzer.getTopCustomersIDs(fewOrders);


        assertTrue(result.isEmpty());
    }

    // Helper methods for com.innowise.test data creation
    private List<Order> createTestOrders() {
        Customer customer1 = new Customer("1", "John Doe", "john@email.com",
                LocalDateTime.now(), 30, "New York");
        Customer customer2 = new Customer("2", "Jane Smith", "jane@email.com",
                LocalDateTime.now(), 25, "London");
        Customer customer3 = new Customer("3", "Bob Johnson", "bob@email.com",
                LocalDateTime.now(), 35, "Paris");

        List<OrderItem> items1 = Arrays.asList(
                new OrderItem("iPhone", 2, 1000.0, Category.ELECTRONICS),
                new OrderItem("MacBook", 1, 2000.0, Category.ELECTRONICS)
        );
        Order order1 = new Order("order1", LocalDateTime.now(), customer1, items1, OrderStatus.DELIVERED);

        List<OrderItem> items2 = Arrays.asList(
                new OrderItem("T-Shirt", 1, 25.0, Category.CLOTHING),
                new OrderItem("Book", 2, 15.0, Category.BOOKS)
        );
        Order order2 = new Order("order2", LocalDateTime.now(), customer2, items2, OrderStatus.PROCESSING);

        List<OrderItem> items3 = List.of(
                new OrderItem("Perfume", 1, 50.0, Category.BEAUTY)
        );
        Order order3 = new Order("order3", LocalDateTime.now(), customer3, items3, OrderStatus.CANCELLED);

        List<OrderItem> items4 = List.of(
                new OrderItem("Book", 3, 20.0, Category.BOOKS)
        );
        Order order4 = new Order("order4", LocalDateTime.now(), customer1, items4, OrderStatus.DELIVERED);

        return Arrays.asList(order1, order2, order3, order4);
    }

    private static List<Order> createSingleProductOrders() {
        Customer customer = new Customer("1", "Test", "com.innowise.test@email.com",
                LocalDateTime.now(), 30, "City");
        List<OrderItem> items = List.of(
                new OrderItem("Laptop", 1, 1000.0, Category.ELECTRONICS)
        );
        Order order = new Order("order1", LocalDateTime.now(), customer, items, OrderStatus.DELIVERED);
        return List.of(order);
    }

    private static List<Order> createTieProductsOrders() {
        Customer customer = new Customer("1", "Test", "com.innowise.test@email.com",
                LocalDateTime.now(), 30, "City");
        List<OrderItem> items = Arrays.asList(
                new OrderItem("Tablet", 6, 300.0, Category.ELECTRONICS),
                new OrderItem("Phone", 5, 500.0, Category.ELECTRONICS)
        );
        Order order = new Order("order1", LocalDateTime.now(), customer, items, OrderStatus.DELIVERED);
        return List.of(order);
    }

    private Order createOrderWithStatus(OrderStatus status, double price) {
        Customer customer = new Customer("1", "Test", "com.innowise.test@email.com",
                LocalDateTime.now(), 30, "City");
        List<OrderItem> items = List.of(
                new OrderItem("Test Product", 1, price, Category.ELECTRONICS)
        );
        return new Order("testOrder", LocalDateTime.now(), customer, items, status);
    }

    private List<Order> createOrdersWithFrequentCustomers() {
        Customer customer1 = new Customer("customer1", "Frequent Buyer 1", "fb1@email.com",
                LocalDateTime.now(), 30, "City1");
        Customer customer2 = new Customer("customer2", "Frequent Buyer 2", "fb2@email.com",
                LocalDateTime.now(), 35, "City2");
        Customer customer3 = new Customer("customer3", "Occasional Buyer", "ob@email.com",
                LocalDateTime.now(), 25, "City3");

        List<Order> orders = new ArrayList<>();

        for (int i = 0; i < 6; i++) {
            orders.add(createOrderForCustomer(customer1, "order1-" + i));
        }

        for (int i = 0; i < 7; i++) {
            orders.add(createOrderForCustomer(customer2, "order2-" + i));
        }

        for (int i = 0; i < 3; i++) {
            orders.add(createOrderForCustomer(customer3, "order3-" + i));
        }

        return orders;
    }

    private Order createOrderForCustomer(Customer customer, String orderId) {
        List<OrderItem> items = List.of(
                new OrderItem("Product", 1, 10.0, Category.ELECTRONICS)
        );
        return new Order(orderId, LocalDateTime.now(), customer, items, OrderStatus.DELIVERED);
    }
}
