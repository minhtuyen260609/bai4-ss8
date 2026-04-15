package org.example.bai4ss8.service;

import org.example.bai4ss8.dto.RegisterRequest;
import org.example.bai4ss8.validation.ValidationError;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RegisterServiceTest {
    private final RegisterService registerService = new RegisterService();

    @Test
    void shouldReturnNoErrorWhenPasswordsMatch() {
        RegisterRequest request = new RegisterRequest("alice", "123456", "123456");

        List<ValidationError> errors = registerService.validate(request);

        assertTrue(errors.isEmpty());
    }

    @Test
    void shouldReturnMismatchErrorWhenPasswordsAreDifferent() {
        RegisterRequest request = new RegisterRequest("alice", "123456", "654321");

        List<ValidationError> errors = registerService.validate(request);

        assertEquals(1, errors.size());
        assertEquals("confirmPassword", errors.get(0).getField());
    }

    @Test
    void shouldReturnRequiredErrorsWhenPasswordsAreNull() {
        RegisterRequest request = new RegisterRequest("alice", null, null);

        List<ValidationError> errors = registerService.validate(request);

        assertEquals(2, errors.size());
    }
}
