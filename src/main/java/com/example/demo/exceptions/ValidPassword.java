package com.example.demo.exceptions;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Constraint(validatedBy = {PasswordValidator.class})
public @interface ValidPassword {
    String message() default "Password must contain uppercase, lowercase, special character, min 10 chars";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
