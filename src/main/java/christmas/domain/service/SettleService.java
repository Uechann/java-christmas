package christmas.domain.service;

import christmas.domain.model.Order;
import christmas.domain.repository.OrderRepository;
import christmas.view.dto.EventResultDto;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static christmas.global.constant.constant.*;

public class SettleService {

    private final OrderRepository orderRepository;

    public SettleService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public EventResultDto settle(int dayOfMonth) {
        // 크리스마스 이벤트 할인
        Map<String, Integer> discounts = new LinkedHashMap<>();
        initializeDiscountMap(discounts);

        List<Order> orders = orderRepository.findAll();
        int previousTotalPrice = orders.stream()
                .mapToInt(Order::getOrderPrice)
                .sum();

        if (previousTotalPrice > 10_000) {
            applyEvent(dayOfMonth, discounts, orders);
        }

        if (isOverPresentationPrice(previousTotalPrice)) {
            discounts.put("presentation", PRESENT_DISCOUNT_PRICE);
        }

        // 이벤트 배지 부여 해택 금액에 따라 차등 적용
        int discountSum = discounts.values().stream()
                .mapToInt(Integer::intValue)
                .sum();

        String evenBadge = getEvenBadge(discountSum);

        return EventResultDto.of(
                dayOfMonth,
                orders,
                previousTotalPrice,
                isOverPresentationPrice(previousTotalPrice),
                discounts.get("christmas"),
                discounts.get("weekdays"),
                discounts.get("weekend"),
                discounts.get("special"),
                discounts.get("presentation"),
                discountSum,
                previousTotalPrice - discountSum + PRESENT_DISCOUNT_PRICE,
                evenBadge
        );
    }

    private boolean isOverPresentationPrice(int previousTotalPrice) {
        return previousTotalPrice > 120_000;
    }

    public void applyEvent(int dayOfMonth, Map<String, Integer> discounts, List<Order> orders) {
        if (dayOfMonth <= 25) {
            discounts.put("christmas", CHRISTMAS_DISCOUNT_DEFAULT_PRICE + (100 * (dayOfMonth - 1)));
        }

        DayOfWeek dayOfWeek = LocalDate.of(2024, 12, dayOfMonth).getDayOfWeek();
        // 평일(일-목)
        if (WEEKDAYS_VALUES.contains(dayOfWeek.getValue())) {
            discounts.put("weekdays", WEEKDAYS_DISCOUNT_PRICE * getDesertQuantityCount(orders));
        }

        // 주말(금,토)
        if (WEEKEND_VALUES.contains(dayOfWeek.getValue())) {
            discounts.put("weekend", WEEKEND_DISCOUNT_PRICE * getMainOrderCount(orders));
        }

        // 특별 할인
        if (SPECIAL_DISCOUNT_DAYS.contains(dayOfMonth)) {
            discounts.put("special", SPECIAL_DISCOUNT_PRICE);
        }
    }

    private int getMainOrderCount(List<Order> orders) {
        return orders.stream()
                .filter(Order::isMainMenu)
                .mapToInt(Order::getQuantity)
                .sum();
    }

    private int getDesertQuantityCount(List<Order> orders) {
        return orders.stream()
                .filter(Order::isDesertMenu)
                .mapToInt(Order::getQuantity)
                .sum();
    }

    // TODO: 이벤트 뱃지 객체화
    public String getEvenBadge(int discountSum) {
        if (discountSum >= EVENT_BADGE_STAR && discountSum < EVENT_BADGE_TREE) {
            return "별";
        }

        if (discountSum >= EVENT_BADGE_TREE && discountSum < EVENT_BADGE_SANTA) {
            return "트리";
        }

        if (discountSum >= EVENT_BADGE_SANTA) {
            return "산타";
        }
        return "없음";
    }

    private static void initializeDiscountMap(Map<String, Integer> discounts) {
        discounts.put("christmas", 0);
        discounts.put("weekdays", 0);
        discounts.put("weekend", 0);
        discounts.put("special", 0);
        discounts.put("presentation", 0);
    }
}
