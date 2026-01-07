package christmas.domain.service;

import christmas.domain.model.Order;
import christmas.domain.model.menu.Menu;
import christmas.domain.repository.MenuRepository;
import christmas.domain.repository.OrderRepository;

import static christmas.global.exception.ErrorMessage.INVALID_MENU_ORDER;

public class OrderService {

    private final MenuRepository menuRepository;
    private final OrderRepository orderRepository;

    public OrderService(MenuRepository menuRepository, OrderRepository orderRepository) {
        this.menuRepository = menuRepository;
        this.orderRepository = orderRepository;
    }

    public void simulateOrder(int dayOfMonth, String orderMenuAndQuantity) {
        // 메뉴 파싱
        String[] menuQuantities = orderMenuAndQuantity.split(",");
        for (String menuQuantity : menuQuantities) {
            String[] menuAndQuantity = menuQuantity.split("-");
            String menuName = menuAndQuantity[0];
            int quantity = Integer.parseInt(menuAndQuantity[1]);

            Menu menu = menuRepository.findByName(menuName)
                    .orElseThrow(() -> new IllegalArgumentException(INVALID_MENU_ORDER.getValue()));
            orderRepository.findByName(menuName)
                            .ifPresent(order -> {
                                throw new IllegalArgumentException(INVALID_MENU_ORDER.getValue());
                            });
            orderRepository.save(Order.of(menu, quantity));
        }
    }
}
