package com.witcher;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;

import static com.witcher.PasswordValidator.validatePassword;
import static com.witcher.ValidationResult.SMALL_LENGTH;
import static com.witcher.ValidationResult.SUCCESS;
import static org.assertj.core.api.Assertions.assertThat;

class PasswordValidatorTest {

    @ParameterizedTest
    @MethodSource("provideValidatePasswords")
    void mustSuccessValidateTest(String password) {
        var result = validatePassword(password);
        assertThat(result).isEqualTo(SUCCESS);
    }

    @ParameterizedTest
    @MethodSource("provideSmallLengthPasswords")
    void mustFailedWhenSmallLengthTest(String password) {
        var result = validatePassword(password);
        assertThat(result).isEqualTo(SMALL_LENGTH);
    }

    static List<String> provideValidatePasswords() {
        return List.of(
                "qwgRt34f_56"
        );
    }

    static List<String> provideSmallLengthPasswords() {
        return List.of(
                "Qe",
                "qwgRt3",
                "___1",
                "RRRRRR"
        );
    }
}
