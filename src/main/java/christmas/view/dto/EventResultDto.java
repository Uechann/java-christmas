package christmas.view.dto;

import christmas.domain.model.Order;

import java.util.List;

public record EventResultDto(
        List<OrderResultDto> orderResultDtos,

        int previousPrice,              // 할인 이전 금액

        boolean presentationExist,      // 증정 여부

        int christmasDiscount,          // 크리스마스 할인
        int weekdaysDiscount,           // 평일 할인
        int weekendDiscount,            // 주말 할인
        int specialDiscount,            // 특별 할인
        int presentationDiscount,       // 증정 할인

        int totalDiscount,              // 할인 총 금액

        int finalPrice,                 // 최종 금액

        String eventBadge               // 이벤트 배지 이름
) {
    public static EventResultDto of(
            List<Order> orders,
            int previousPrice,
            boolean presentationExist,

            int christmasDiscount,
            int weekdaysDiscount,
            int weekendDiscount,
            int specialDiscount,
            int presentationDiscount,

            int totalDiscount,
            int finalPrice,
            String eventBadge
    ) {
        return new EventResultDto(
                orders.stream()
                        .map(OrderResultDto::of)
                        .toList(),
                previousPrice,
                presentationExist,
                christmasDiscount,
                weekdaysDiscount,
                weekendDiscount,
                specialDiscount,
                presentationDiscount,
                totalDiscount,
                finalPrice,
                eventBadge
        );
    }
}
