package lotto.domain;

import java.text.DecimalFormat;
import java.util.Objects;

public class PrizeMoney {
    private static final DecimalFormat MONEY_FORMAT = new DecimalFormat("#,###");

    private final long amount;

    public PrizeMoney(long amount) {
        this.amount = amount;
    }

    public PrizeMoney add(PrizeMoney other) {
        return new PrizeMoney(this.amount + other.amount);
    }

    public PrizeMoney multiply(int count) {
        return new PrizeMoney(this.amount * count);
    }

    public String toFormattedString() {
        return MONEY_FORMAT.format(amount);
    }

    public ProfitRate calculateProfitRateAgainst(Money investment) {
        return ProfitRate.from(this, investment);
    }

    long getAmountForCalculation() {
        return amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PrizeMoney)) return false;
        PrizeMoney that = (PrizeMoney) o;
        return amount == that.amount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount);
    }

}