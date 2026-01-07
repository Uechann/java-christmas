package christmas.global.validator;

import static christmas.global.constant.Pattern.DAY_OF_MONTH_PATTERN;
import static christmas.global.constant.Pattern.ORDER_MENU_AND_QUANTITY;
import static christmas.global.exception.ErrorMessage.INVALID_DAY_OF_MONTH;
import static christmas.global.exception.ErrorMessage.INVALID_MENU_ORDER;

public class InputValidator {
    public static void validateDayOfMonth(String dayInput) {
        if (!dayInput.matches(DAY_OF_MONTH_PATTERN)) {
            throw new IllegalArgumentException(INVALID_DAY_OF_MONTH.getValue());
        }
    }

    public static void validateOrderMenuAndQuantity(String orderMenuAndQuantity) {
        if (!orderMenuAndQuantity.matches(ORDER_MENU_AND_QUANTITY)) {
            throw new IllegalArgumentException(INVALID_MENU_ORDER.getValue());
        }
    }
}
