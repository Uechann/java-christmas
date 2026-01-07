package christmas.global.constant;

public class Pattern {

    public static final String DAY_OF_MONTH_PATTERN = "^[1-9]|[1-2][0-9]|[3][01]$";


    public static final String MENU = "[가-힣]+";
    public static final String QUANTITY = "[1-9][0-9]*";
    public static final String MENU_QUANTITY = MENU + "-" + QUANTITY;


    public static final String ORDER_MENU_AND_QUANTITY = "^(" +MENU_QUANTITY + ")" + "(," + MENU_QUANTITY + ")*$";
}