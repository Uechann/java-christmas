package christmas.global.exception;

public enum ErrorMessage {
    // 날짜
    INVALID_DAY_OF_MONTH("[ERROR] 유효하지 않은 날짜입니다. 다시 입력해 주세요."),

    // 주문
    INVALID_MENU_ORDER("[ERROR] 유효하지 않은 주문입니다. 다시 입력해 주세요.");

    private String value;

    ErrorMessage(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
