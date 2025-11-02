package lotto;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.error.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BonusNumberTest {

    @Test
    @DisplayName("유효한 보너스 번호로 객체를 생성한다.")
    void createValidBonusNumber() {
        BonusNumber bonusNumber = new BonusNumber(7, List.of(1, 2, 3, 4, 5, 6));

        assertThat(bonusNumber.getNumber()).isEqualTo(7);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46, 100, -1})
    @DisplayName("1~45 범위를 벗어나면 예외가 발생한다.")
    void createBonusNumberWithOutOfRange(int number) {
        assertThatThrownBy(() -> new BonusNumber(number, List.of(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_BONUS_RANGE.message());
    }

    @Test
    @DisplayName("당첨 번호와 중복되면 예외가 발생한다.")
    void createBonusNumberWithDuplication() {
        assertThatThrownBy(() -> new BonusNumber(6, List.of(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_BONUS_DUPLICATE.message());
    }
}
