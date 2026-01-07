package christmas.domain.service;

import christmas.domain.model.Order;
import christmas.domain.repository.OrderRepository;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static christmas.global.constant.constant.*;

public class settleService {

    private final OrderRepository orderRepository;

    public settleService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void settle(int dayOfMonth) {
        // 크리스마스 이벤트 할인
        Map<String, Integer> discounts = new LinkedHashMap<>();
        discounts.put("christmas", 0);
        discounts.put("weekdays", 0);
        discounts.put("weekend", 0);
        discounts.put("special", 0);
        discounts.put("presentation", 0);

        List<Order> orders = orderRepository.findAll();
        int previousTotalPrice = orders.stream()
                .mapToInt(Order::getOrderPrice)
                .sum();

        if (previousTotalPrice > 10_000) {
            applyEvent(dayOfMonth, discounts, orders);
        }

        if (previousTotalPrice > 120_000) {
            discounts.put("presentation", PRESENT_DISCOUNT_PRICE);
        }


    }

    public void applyEvent(int dayOfMonth, Map<String, Integer> discounts, List<Order> orders) {
        if (dayOfMonth <= 25) {
            discounts.put("christmas", CHRISTMAS_DISCOUNT_DEFAULT_PRICE + (100 * (dayOfMonth - 1)));
        }

        // 12월 이벤트 (2024.12.dayOfMonth)
        LocalDate date = LocalDate.of(2024, 12, dayOfMonth);
        DayOfWeek dayOfWeek = date.getDayOfWeek();

        // 평일(일-목)
        if (WEEKDAYS_VALUES.contains(dayOfWeek.getValue())) {
            int desertOrderCount = (int) orders.stream()
                    .filter(Order::isDesertMenu)
                    .count();
            discounts.put("weekdays", WEEKDAYS_DISCOUNT_PRICE * desertOrderCount);
        }

        // 주말(금,토)
        if (WEEKEND_VALUES.contains(dayOfWeek.getValue())) {
            int mainOrderCount = (int) orders.stream()
                    .filter(Order::isMainMenu)
                    .count();
            discounts.put("weekend", WEEKEND_DISCOUNT_PRICE * mainOrderCount);
        }

        // 특별 할인
        if (SPECIAL_DISCOUNT_DAYS.contains(dayOfMonth)) {
            discounts.put("special", SPECIAL_DISCOUNT_PRICE);
        }

        // 이벤트 배지 부여

    }
}
