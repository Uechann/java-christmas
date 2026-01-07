package christmas.view.dto;

import christmas.domain.model.Order;

import java.util.List;

public record EventResultDto(

        int dayOfMonth,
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
            int dayOfMonth,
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
                dayOfMonth,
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

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        orderResult(stringBuilder);
        previousPrice(stringBuilder);
        presentationMenu(stringBuilder);
        discount(stringBuilder);
        totalDiscount(stringBuilder);
        finalPrice(stringBuilder);
        eventBadge(stringBuilder);
        return stringBuilder.toString();
    }

    private void totalDiscount(StringBuilder stringBuilder) {
        stringBuilder.append("\n").append("<총혜택 금액>").append("\n");

        if (totalDiscount != 0) {
            stringBuilder.append("-");
        }
        stringBuilder.append(String.format("%,d", totalDiscount)).append("원").append("\n");
    }

    private void eventBadge(StringBuilder stringBuilder) {
        stringBuilder.append("\n").append("<12월 이벤트 배지>").append("\n");
        stringBuilder.append(eventBadge);
    }

    private void finalPrice(StringBuilder stringBuilder) {
        stringBuilder.append("\n").append("<할인 후 예상 결제 금액>").append("\n");
        stringBuilder.append(String.format("%,d", finalPrice)).append("원").append("\n");
    }

    private void discount(StringBuilder stringBuilder) {
        stringBuilder.append("\n").append("<혜택 내역>").append("\n");

        if (christmasDiscount == 0 && weekdaysDiscount == 0
                && weekendDiscount == 0 && presentationDiscount == 0) {
            stringBuilder.append("없음").append("\n");
            return;
        }

        christmasDiscount(stringBuilder);
        weekDaysDiscount(stringBuilder);
        weekendDiscount(stringBuilder);
        specialDiscount(stringBuilder);
        presentationDiscount(stringBuilder);
    }

    private void specialDiscount(StringBuilder stringBuilder) {
        if (specialDiscount == 0) {
            return;
        }
        stringBuilder.append("특별 할인: ").append("-").append(String.format("%,d", specialDiscount)).append("원").append("\n");
    }

    private void presentationDiscount(StringBuilder stringBuilder) {
        if (!presentationExist) {
            return;
        }
        stringBuilder.append("증정 이벤트: ").append("-").append(String.format("%,d", presentationDiscount)).append("원").append("\n");
    }

    private void weekendDiscount(StringBuilder stringBuilder) {
        if (weekendDiscount == 0) {
            return;
        }
        stringBuilder.append("주말 할인: ").append("-").append(String.format("%,d", weekendDiscount)).append("원").append("\n");
    }

    private void weekDaysDiscount(StringBuilder stringBuilder) {
        if (weekdaysDiscount == 0) {
            return;
        }
        stringBuilder.append("평일 할인: ").append("-").append(String.format("%,d", weekdaysDiscount)).append("원").append("\n");
    }

    private void christmasDiscount(StringBuilder stringBuilder) {
        if (christmasDiscount == 0) {
            return;
        }
        stringBuilder.append("크리스마스 디데이 할인: ").append("-").append(String.format("%,d", christmasDiscount)).append("원").append("\n");
    }

    private void presentationMenu(StringBuilder stringBuilder) {
        stringBuilder.append("\n").append("<증정 메뉴>").append("\n");
        if (presentationExist) {
            stringBuilder.append("샴페인 1개").append("\n");
        }

        if (!presentationExist){
            stringBuilder.append("없음").append("\n");
        }
    }

    private void previousPrice(StringBuilder stringBuilder) {
        stringBuilder.append("\n").append("<할인 전 총주문 금액>").append("\n");
        stringBuilder.append(String.format("%,d", previousPrice)).append("원").append("\n");
    }

    private void orderResult(StringBuilder stringBuilder) {
        stringBuilder.append("\n").append("<주문 메뉴>").append("\n");
        for (OrderResultDto orderResultDto : orderResultDtos) {
            stringBuilder.append(orderResultDto.toString()).append("\n");
        }
    }
}
