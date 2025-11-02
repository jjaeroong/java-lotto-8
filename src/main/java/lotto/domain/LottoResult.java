package lotto.domain;

import static lotto.common.LottoConstants.ZERO;

import java.util.EnumMap;
import java.util.Map;
import lotto.view.StatisticPrinter;

public class LottoResult {
    private final Map<LottoRank, Integer> rankCounts;

    public LottoResult() {
        this.rankCounts = new EnumMap<>(LottoRank.class);
        initializeRankCounts();
    }

    private void initializeRankCounts() {
        for (LottoRank rank : LottoRank.values()) {
            if (rank.isWinning()) {
                rankCounts.put(rank, 0);
            }
        }
    }

    public void addRank(LottoRank rank) {
        if (rank.isWinning()) {
            rankCounts.put(rank, rankCounts.get(rank) + 1);
        }
    }

    public PrizeMoney calculateTotalPrize() {
        return rankCounts.entrySet().stream()
                .map(entry -> calculatePrizeForRank(entry.getKey(), entry.getValue()))
                .reduce(ZERO, PrizeMoney::add);
    }

    private PrizeMoney calculatePrizeForRank(LottoRank rank, int winnerCount) {
        return rank.calculatePrize(winnerCount);
    }

    private int getCount(LottoRank rank) {
        return rankCounts.getOrDefault(rank, 0);
    }

    public void printProfitRateOn(StatisticPrinter printer, Money investment) {
        PrizeMoney totalPrize = calculateTotalPrize();
        ProfitRate profitRate = investment.calculateProfitRate(totalPrize);
        printer.printProfitRate(profitRate);
    }
}