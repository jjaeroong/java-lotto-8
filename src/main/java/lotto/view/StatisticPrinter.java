package lotto.view;

import lotto.domain.MatchCount;
import lotto.domain.PrizeMoney;
import lotto.domain.ProfitRate;

public interface StatisticPrinter {
    void printNormalRank(MatchCount matchCount, PrizeMoney prizeMoney, int count);
    void printSecondRank(PrizeMoney prizeMoney, int count);
    void printProfitRate(ProfitRate rate);
}

