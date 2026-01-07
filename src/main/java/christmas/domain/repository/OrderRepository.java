package christmas.domain.repository;

import christmas.domain.model.Order;

import java.util.*;

public class OrderRepository {

    private final Map<String, Order> orders = new LinkedHashMap<>();

    public void save(Order order) {
        orders.put(order.getMenu().getName(), order);
    }

    public Optional<Order> findByName(String menuName) {
        return Optional.ofNullable(orders.get(menuName));
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }
}
