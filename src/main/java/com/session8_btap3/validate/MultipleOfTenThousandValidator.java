package com.session8_btap3.validate;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator
        implements ConstraintValidator<MultipleOfTenThousand, Long> {

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {

        //  best Practice: null -> return true
        if (value == null) {
            return true;
        }

        // không cần check < 50000 (để @Min xử lý)

        return value % 10000 == 0;
    }
}
