package lotto.domain;

import java.util.List;
import lotto.view.LottoPrinter;

public class Lottos {
    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public int getCount() {
        return lottos.size();
    }

    public LottoResult calculateResult(WinningNumbers winningNumbers) {
        LottoResult result = new LottoResult();

        for (Lotto lotto : lottos) {
            LottoRank rank = winningNumbers.judgeRank(lotto);
            result.addRank(rank);
        }

        return result;
    }

    public void printAllOn(LottoPrinter printer) {
        printer.printPurchaseCount(lottos.size());
        for (Lotto lotto : lottos) {
            lotto.printSortedOn(printer);
        }
        printer.printEmptyLine();
    }
}
