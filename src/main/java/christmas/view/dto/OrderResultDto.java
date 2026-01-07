package christmas.view.dto;

import christmas.domain.model.Order;

public record OrderResultDto(
        String menuName,
        int quantity
) {
    public static OrderResultDto of(Order order) {
        return new OrderResultDto(order.getMenu().getName(), order.getQuantity());
    }
}
