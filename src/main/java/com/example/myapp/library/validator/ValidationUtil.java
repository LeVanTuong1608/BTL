package com.example.myapp.library.validator;

import com.example.myapp.library.exception.ValidationException;

public class ValidationUtil {
    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static void requireNotBlank(String value, String fieldName) {
        if (isBlank(value)) {
            throw new ValidationException(fieldName + " không được để trống");
        }
    }

    public static void requirePositiveNumber(int value, String fieldName) {
        if (value <= 0) {
            throw new ValidationException(fieldName + " phải lớn hơn 0");
        }
    }

    public static void requireValidEmail(String email) {
        if (isBlank(email) || !email.contains("@") || !email.contains(".")) {
            throw new ValidationException("Email không hợp lệ");
        }
    }

    public static void requireValidPhone(String phone) {
        if (isBlank(phone) || phone.length() < 9) {
            throw new ValidationException("Số điện thoại không hợp lệ");
        }
    }

    public static void requireValidCode(String code, String fieldName) {
        if (isBlank(code)) {
            throw new ValidationException(fieldName + " không được để trống");
        }
    }
}
