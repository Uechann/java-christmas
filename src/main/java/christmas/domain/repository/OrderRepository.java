package christmas.domain.repository;

import christmas.domain.model.Order;
import christmas.domain.model.menu.Menu;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class OrderRepository {

    private final Map<String, Order> orders = new LinkedHashMap<>();

    public void save(Order order) {
        orders.put(order.getMenu().getName(), order);
    }

    public Optional<Order> findByName(String menuName) {
        return Optional.ofNullable(orders.get(menuName));
    }
}
