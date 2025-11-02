package lotto.view;

public class OutputView {

    public void printPurchaseAmountMessage() {
        System.out.println(InputMessage.REQUEST_PURCHASE_AMOUNT.getMessage());
    }

    public void printWinningNumbersMessage() {
        System.out.println(InputMessage.REQUEST_WINNING_NUMBERS.getMessage());
    }

    public void printBonusNumberMessage() {
        System.out.println(InputMessage.REQUEST_BONUS_NUMBER.getMessage());
    }
}