package lotto.view;

import static lotto.common.LottoConstants.*;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Money;
import lotto.error.ErrorMessage;

public class InputView {
    public Money readMoney() {
        System.out.println(InputMessage.REQUEST_PURCHASE_AMOUNT.getMessage());
        String input = Console.readLine();
        int amount = parseInteger(input);
        return new Money(amount);
    }

    public List<Integer> readWinningNumbers() {
        System.out.println(InputMessage.REQUEST_WINNING_NUMBERS.getMessage());
        String input = Console.readLine();
        return parseNumbers(input);
    }

    private List<Integer> parseNumbers(String input) {
        String[] tokens = input.split(NUMBER_DELIMITER);
        return Arrays.stream(tokens)
                .map(String::trim)
                .map(this::parseInteger)
                .collect(Collectors.toList());
    }

    public int readBonusNumber() {
        System.out.println(InputMessage.REQUEST_BONUS_NUMBER.getMessage());
        String input = Console.readLine();
        return parseInteger(input);
    }

    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT_NOT_NUMBER.message());
        }
    }
}