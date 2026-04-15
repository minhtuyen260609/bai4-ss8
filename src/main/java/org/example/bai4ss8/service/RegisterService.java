package org.example.bai4ss8.service;

import org.example.bai4ss8.dto.RegisterRequest;
import org.example.bai4ss8.validation.FieldMatchValidator;
import org.example.bai4ss8.validation.ValidationError;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RegisterService {
    private final FieldMatchValidator fieldMatchValidator;

    public RegisterService() {
        this.fieldMatchValidator = new FieldMatchValidator();
    }

    public List<ValidationError> validate(RegisterRequest request) {
        List<ValidationError> errors = new ArrayList<>();

        validateRequired("username", request.getUsername(), "Username khong duoc de trong.", errors);
        validateRequired("password", request.getPassword(), "Password khong duoc de trong.", errors);
        validateRequired("confirmPassword", request.getConfirmPassword(), "Confirm password khong duoc de trong.", errors);

        if (!hasError(errors, "password") && !hasError(errors, "confirmPassword")) {
            Optional<ValidationError> fieldMatchError = fieldMatchValidator.validate(request);
            fieldMatchError.ifPresent(errors::add);
        }

        return errors;
    }

    private void validateRequired(String field, String value, String message, List<ValidationError> errors) {
        if (value == null || value.trim().isEmpty()) {
            errors.add(new ValidationError(field, message));
        }
    }

    private boolean hasError(List<ValidationError> errors, String field) {
        for (ValidationError error : errors) {
            if (field.equals(error.getField())) {
                return true;
            }
        }
        return false;
    }
}
