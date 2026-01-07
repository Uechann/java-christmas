package christmas.global.constant;

public class Pattern {

    /* -----------------------------
     * 0) 공백/라인 기본
     * ----------------------------- */
    // 공백(스페이스/탭 등)
    public static final String WS = "\\s+";
    public static final String OPT_WS = "\\s*";

    // 빈 줄(공백만 있는 줄 포함)
    public static final String BLANK_LINE = "^\\s*$";

    // 트림(trim) 전제 없이 "앞뒤 공백 허용" 전체 라인 패턴을 만들 때
    public static String allowTrim(String inner) {
        return "^\\s*(?:" + inner + ")\\s*$";
    }

    /* -----------------------------
     * 1) 기본 토큰 / 숫자
     * ----------------------------- */
    // 0 포함 정수
    public static final String UINT = "0|[1-9][0-9]*";
    // 양의 정수(1 이상)
    public static final String POS_INT = "[1-9][0-9]*";
    // 음수 포함 정수
    public static final String INT = "-?(0|[1-9][0-9]*)";

    // 소수(정수부 optional)  12.34 / 0.5 / .5
    public static final String DECIMAL = "-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?|-?\\.[0-9]+";

    // 천 단위 콤마 숫자 (1,234,567) 또는 일반 숫자
    public static final String INT_WITH_COMMA = "(?:[1-9][0-9]{0,2}(?:,[0-9]{3})*|0)";

    // 퍼센트 (0~100 같은 의미 범위는 코드에서 체크 권장)
    public static final String PERCENT = "(?:100|[0-9]{1,2})(?:\\.[0-9]+)?%";

    /* -----------------------------
     * 2) 식별자 / 이름 / 심볼류
     * ----------------------------- */
    // 네가 쓰던 심볼: 대문자 1~5
    public static final String SYMBOL = "[A-Z]{1,5}";
    // 대소문자 모두 허용 1~10 (원하면 조절)
    public static final String ALPHA_ID = "[A-Za-z]{1,10}";
    // 알파+숫자+언더스코어 1~20 (ex: user_01)
    public static final String SLUG = "[A-Za-z0-9_]{1,20}";

    // 한글 이름(공백 없이 2~10)
    public static final String KOREAN_NAME = "[가-힣]{2,10}";
    // 한글+영문+숫자+공백 일부 허용(닉네임용, 2~20) - 실전에서 자주 씀
    public static final String DISPLAY_NAME = "[A-Za-z0-9가-힣 ]{2,20}";

    /* -----------------------------
     * 3) CSV / 리스트 / key=value 리스트
     * ----------------------------- */
    // "AAPL,MSFT,TSLA" (앞뒤 공백 허용, 토큰 사이 공백 허용)
    public static final String SYMBOL_LIST =
            allowTrim(SYMBOL + "(?:" + OPT_WS + "," + OPT_WS + SYMBOL + ")*");

    // 일반 CSV 토큰(쉼표 없는 문자열 1~20) 리스트
    public static final String CSV_TOKEN = "[^,\\s]{1,20}";
    public static final String CSV_LIST =
            allowTrim(CSV_TOKEN + "(?:" + OPT_WS + "," + OPT_WS + CSV_TOKEN + ")*");

    // key=value 리스트: "AAPL=10,MSFT=3"
    public static final String KV_PAIR = SYMBOL + OPT_WS + "=" + OPT_WS + POS_INT;
    public static final String KV_LIST =
            allowTrim(KV_PAIR + "(?:" + OPT_WS + "," + OPT_WS + KV_PAIR + ")*");

    // Map 스타일: "key:value" 리스트
    public static final String COLON_PAIR = CSV_TOKEN + OPT_WS + ":" + OPT_WS + CSV_TOKEN;
    public static final String COLON_LIST =
            allowTrim(COLON_PAIR + "(?:" + OPT_WS + "," + OPT_WS + COLON_PAIR + ")*");

    /* -----------------------------
     * 4) 계좌/ID/날짜/시간
     * ----------------------------- */
    // 네가 쓰던 계좌 ID: 0000-00-0000000
    public static final String ACCOUNT_ID = "[0-9]{4}-[0-9]{2}-[0-9]{7}";
    // UUID
    public static final String UUID =
            "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}";

    // ISO 날짜(형식만): 2026-01-10
    public static final String DATE_ISO = "\\d{4}-\\d{2}-\\d{2}";
    // 시간(형식만): 13:05
    public static final String TIME_HHMM = "(?:[01]\\d|2[0-3]):[0-5]\\d";
    // ISO datetime(형식만): 2026-01-10T13:05
    public static final String DATETIME_ISO = DATE_ISO + "T" + TIME_HHMM;

    /* -----------------------------
     * 5) 커맨드 패턴(콘솔 최종 코테에서 특히 유용)
     * ----------------------------- */
    // 공통 커맨드 키워드
    public static final String CMD = "[A-Z_]+";

    // HELP / EXIT / QUIT 같은 단일 커맨드
    public static final String SINGLE_COMMAND =
            allowTrim("(?:HELP|EXIT|QUIT|BACK)");

    // "COMMAND arg1 arg2 ..." 형태 (공백 분리 토큰)
    public static final String TOKEN = "[^\\s]+";
    public static final String COMMAND_WITH_ARGS =
            allowTrim(CMD + "(?:" + WS + TOKEN + ")*");

    /* -----------------------------
     * 6) 주식 거래/주문 도메인 확장 (네 코드와 찰떡)
     * ----------------------------- */
    // BUY|SELL 외에 시장가/지정가 타입이 있을 수 있음
    public static final String SIDE = "(?:BUY|SELL)";
    public static final String ORDER_TYPE = "(?:LIMIT|MARKET)";
    public static final String TIF = "(?:GTC|IOC|FOK)"; // time-in-force

    // "ORDER <accountId> <symbol> <side> <qty> <price>"
    // price는 MARKET이면 생략하게 만들고 싶다면 별도 패턴 권장 (아래 참고)
    public static final String ORDER_LINE =
            allowTrim("ORDER" + WS + ACCOUNT_ID + WS + SYMBOL + WS + SIDE + WS + POS_INT + WS + POS_INT);

    // "CANCEL <orderId>"
    public static final String CANCEL_LINE =
            allowTrim("CANCEL" + WS + POS_INT);

    // "AMEND <orderId> <qty> <price>"
    public static final String AMEND_LINE =
            allowTrim("AMEND" + WS + POS_INT + WS + POS_INT + WS + POS_INT);

    // "DEPOSIT <accountId> <amount>"
    public static final String DEPOSIT_LINE =
            allowTrim("DEPOSIT" + WS + ACCOUNT_ID + WS + POS_INT);

    // "WITHDRAW <accountId> <amount>"
    public static final String WITHDRAW_LINE =
            allowTrim("WITHDRAW" + WS + ACCOUNT_ID + WS + POS_INT);

    // "BALANCE <accountId>"
    public static final String BALANCE_LINE =
            allowTrim("BALANCE" + WS + ACCOUNT_ID);

    // "PRICE <symbol>"
    public static final String PRICE_LINE =
            allowTrim("PRICE" + WS + SYMBOL);

    // "SET_PRICE <symbol> <price>" (시세 주입용)
    public static final String SET_PRICE_LINE =
            allowTrim("SET_PRICE" + WS + SYMBOL + WS + POS_INT);

    // "PORTFOLIO <accountId>"
    public static final String PORTFOLIO_LINE =
            allowTrim("PORTFOLIO" + WS + ACCOUNT_ID);

    /* -----------------------------
     * 7) ‘선택 인자’가 있는 커맨드 예시
     * ----------------------------- */
    // MARKET 주문: "ORDER <accountId> <symbol> <side> <qty> MARKET"
    public static final String ORDER_MARKET_LINE =
            allowTrim("ORDER" + WS + ACCOUNT_ID + WS + SYMBOL + WS + SIDE + WS + POS_INT + WS + "MARKET");

    // LIMIT 주문: "ORDER <accountId> <symbol> <side> <qty> <price> LIMIT"
    public static final String ORDER_LIMIT_LINE =
            allowTrim("ORDER" + WS + ACCOUNT_ID + WS + SYMBOL + WS + SIDE + WS + POS_INT + WS + POS_INT + WS + "LIMIT");

    /* -----------------------------
     * 8) 입력 검증에 유용한 '금지' 패턴
     * ----------------------------- */
    // 제어문자 포함 여부 (있으면 불량 입력)
    public static final String HAS_CONTROL_CHAR = ".*\\p{Cntrl}+.*";
    // 연속된 공백이 너무 많은 경우(옵션)
    public static final String TOO_MANY_SPACES = ".* {3,}.*";

    /* -----------------------------
     * 9) (권장) java.util.regex.Pattern 미리 컴파일
     * ----------------------------- */
    public static final java.util.regex.Pattern P_ACCOUNT_ID = java.util.regex.Pattern.compile(allowTrim(ACCOUNT_ID));
    public static final java.util.regex.Pattern P_SYMBOL_LIST = java.util.regex.Pattern.compile(SYMBOL_LIST);
    public static final java.util.regex.Pattern P_KV_LIST = java.util.regex.Pattern.compile(KV_LIST);
    public static final java.util.regex.Pattern P_ORDER = java.util.regex.Pattern.compile(ORDER_LINE);
}