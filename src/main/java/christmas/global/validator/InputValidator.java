package christmas.global.validator;

import static christmas.global.constant.Pattern.DAY_OF_MONTH_PATTERN;
import static christmas.global.exception.ErrorMessage.INVALID_DAY_OF_MONTH;

public class InputValidator {
    public static void validateDayOfMonth(String dayInput) {
        if (!dayInput.matches(DAY_OF_MONTH_PATTERN)) {
            throw new IllegalArgumentException(INVALID_DAY_OF_MONTH.getValue());
        }
    }
}
