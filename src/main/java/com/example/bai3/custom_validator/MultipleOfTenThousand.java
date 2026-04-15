package com.example.bai3.custom_validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Constraint(validatedBy = MultipleOfTenThousandValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MultipleOfTenThousand {

    String message() default "Số tiền rút phải là bội số của 10.000 VNĐ";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}