package lotto.view;

import java.util.List;
import lotto.common.InputHandler;
import lotto.domain.Money;

public class InputProcessor {
    private final InputView inputView;
    private final OutputView outputView;
    private final InputParser inputParser;

    public InputProcessor(InputView inputView, OutputView outputView, InputParser inputParser) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputParser = inputParser;
    }

    public Money readMoney() {
        return InputHandler.retryUntilValid(() -> {
            outputView.printPurchaseAmountMessage();
            return inputParser.parseMoney(inputView.readPurchaseAmount());
        });
    }

    public List<Integer> readWinningNumbers() {
        return InputHandler.retryUntilValid(() -> {
            outputView.printWinningNumbersMessage();
            return inputParser.parseWinningNumbers(inputView.readWinningNumbers());
        });
    }

    public int readBonusNumber() {
        return InputHandler.retryUntilValid(() -> {
            outputView.printBonusNumberMessage();
            return inputParser.parseBonusNumber(inputView.readBonusNumber());
        });
    }
}