package christmas.view.dto;

import christmas.domain.model.Order;

public record OrderResultDto(
        String menuName,
        int quantity
) {
    public static OrderResultDto of(Order order) {
        return new OrderResultDto(order.getMenu().getName(), order.getQuantity());
    }

    @Override
    public String toString() {
        return String.format("%s %d개", menuName, quantity);
    }
}
