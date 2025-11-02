package lotto.common;

import lotto.domain.PrizeMoney;

public class LottoConstants {
    public static final int MIN_MONEY_AMOUNT = 0;
    public static final int LOTTO_NUMBER_MIN = 1;
    public static final int LOTTO_NUMBER_MAX = 45;
    public static final int LOTTO_NUMBER_COUNT = 6;
    public static final int LOTTO_PRICE = 1000;

    public static final String NUMBER_DELIMITER = ",";

    public static final PrizeMoney ZERO = new PrizeMoney(0L);
    private static final int PERCENTAGE_MULTIPLIER = 100;
    public static final int ROUNDING_SCALE = 10;
}
