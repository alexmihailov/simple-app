package com.witcher;

import static com.witcher.ValidationResult.SMALL_LENGTH;
import static com.witcher.ValidationResult.SUCCESS;

final class PasswordValidator {

    static ValidationResult validatePassword(String password) {
        if (password.length() < 8) {
            return SMALL_LENGTH;
        }
        return SUCCESS;
    }
}
