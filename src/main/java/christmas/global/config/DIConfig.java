package christmas.global.config;

import christmas.controller.ChristmasController;
import christmas.domain.repository.MenuRepository;
import christmas.domain.repository.OrderRepository;
import christmas.domain.service.InitialService;
import christmas.domain.service.OrderService;
import christmas.domain.service.SettleService;
import christmas.view.InputView;
import christmas.view.OutputView;

public final class DIConfig {

    private final MenuRepository menuRepository = new MenuRepository();
    private final OrderRepository orderRepository = new OrderRepository();

    public ChristmasController christmasController() {
        return new ChristmasController(
                initialService(),
                orderService(),
                settleService(),
                inputView(),
                outputView()
        );
    }

    public InitialService initialService() {
        return new InitialService(
                menuRepository()
        );
    }

    public OrderService orderService() {
        return new OrderService(
                menuRepository(),
                orderRepository()
        );
    }

    public SettleService settleService() {
        return new SettleService(
                orderRepository()
        );
    }

    public InputView inputView() {
        return new InputView();
    }

    public OutputView outputView() {
        return new OutputView();
    }

    public MenuRepository menuRepository() {
        return menuRepository;
    }

    public OrderRepository orderRepository() {
        return orderRepository;
    }
}