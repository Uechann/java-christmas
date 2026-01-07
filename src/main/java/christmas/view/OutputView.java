package christmas.view;

import christmas.view.dto.EventResultDto;

public class OutputView {

    public OutputView() {}

    public void outputOrderEventResult(EventResultDto eventResultDto) {
        System.out.println("12월 " + eventResultDto.dayOfMonth() + "일에 우테코 식당에서 받을 이벤트 혜택 미리 보기!");
        System.out.println(eventResultDto.toString());
    }
}
