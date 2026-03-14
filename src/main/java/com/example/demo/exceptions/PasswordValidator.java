package com.example.demo.exceptions;

public class PasswordValidator implements jakarta.validation.ConstraintValidator<ValidPassword, String> {
    @Override
    public boolean isValid(String password, jakarta.validation.ConstraintValidatorContext context) {
        if (password == null) {
            return false;
        }
        // Check for minimum length
        if (password.length() < 8) {
            return false;
        }
        // Check for at least one uppercase letter
        if (!password.matches(".*[A-Z].*")) {
            return false;
        }
        // Check for at least one lowercase letter
        if (!password.matches(".*[a-z].*")) {
            return false;
        }
        // Check for at least one digit
        if (!password.matches(".*\\d.*")) {
            return false;
        }
        // Check for at least one special character
        if (!password.matches(".*[@#$%^&+=!].*")) {
            return false;
        }
        return true;
    }
}
