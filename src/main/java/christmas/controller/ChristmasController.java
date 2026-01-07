package christmas.controller;

import christmas.domain.service.InitialService;
import christmas.domain.service.OrderService;
import christmas.global.validator.InputValidator;
import christmas.view.InputView;
import christmas.view.OutputView;

import static christmas.global.util.Retry.retry;

public class ChristmasController {

    private final InitialService initialService;
    private final OrderService orderService;
    private final InputView inputView;
    private final OutputView outputView;

    public ChristmasController(InitialService initialService, OrderService orderService, InputView inputView, OutputView outputView) {
        this.initialService = initialService;
        this.orderService = orderService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        initialService.initialMenus();

        // 날짜 입력
        int dayOfMonth = retry(() -> {
            String dayOfMonthInput = inputView.inputDayOfMonth();
            InputValidator.validateDayOfMonth(dayOfMonthInput);
            return Integer.parseInt(dayOfMonthInput);
        });

        // 메뉴와 수량 입력
        retry(() -> {
            String orderMenuAndQuantity = inputView.inputOrderMenuAndQuantity();
            InputValidator.validateOrderMenuAndQuantity(orderMenuAndQuantity);
            orderService.simulateOrder(orderMenuAndQuantity);
            return null;
        });

        // 이벤트 적용 기능

    }
}
