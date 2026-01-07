package christmas.domain.service;

import christmas.domain.repository.OrderRepository;

import static christmas.global.constant.constant.CHRISTMAS_DISCOUNT_DEFAULT_PRICE;

public class settleService {

    private final OrderRepository orderRepository;

    public settleService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void settle(int dayOfMonth) {
        // 크리스마스 이벤트 할인
        int christmasDiscount = 0;
        int weekdaysDiscount = 0;
        int specialDiscount = 0;
        int presentationDiscount = 0;

        // TODO: 주문 최종 금액이 10,000 이상일 때 크리스마스 이벤트, 12월 이벤트 적용하도록 메서드 분리
        if (dayOfMonth <= 25) {
            christmasDiscount = CHRISTMAS_DISCOUNT_DEFAULT_PRICE + (100 * (dayOfMonth - 1));
        }

        // 12월 이벤트


        // 이벤트 배지 부여

    }
}
