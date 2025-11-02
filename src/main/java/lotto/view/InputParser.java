package lotto.view;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Money;
import lotto.error.ErrorMessage;

public class InputParser {
    private static final String NUMBER_DELIMITER = ",";

    public Money parseMoney(String input) {
        int amount = parseInteger(input);
        return new Money(amount);
    }

    public List<Integer> parseWinningNumbers(String input) {
        String[] tokens = input.split(NUMBER_DELIMITER);
        return Arrays.stream(tokens)
                .map(String::trim)
                .map(this::parseInteger)
                .collect(Collectors.toList());
    }

    public int parseBonusNumber(String input) {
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