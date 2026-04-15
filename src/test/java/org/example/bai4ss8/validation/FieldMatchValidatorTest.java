package org.example.bai4ss8.validation;

import org.example.bai4ss8.dto.RegisterRequest;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FieldMatchValidatorTest {
    private final FieldMatchValidator validator = new FieldMatchValidator();

    @Test
    void shouldPassWhenTwoFieldsAreEqual() {
        RegisterRequest request = new RegisterRequest("alice", "123456", "123456");

        Optional<ValidationError> error = validator.validate(request);

        assertFalse(error.isPresent());
    }

    @Test
    void shouldReturnErrorWhenTwoFieldsAreDifferent() {
        RegisterRequest request = new RegisterRequest("alice", "123456", "654321");

        Optional<ValidationError> error = validator.validate(request);

        assertTrue(error.isPresent());
    }

    @Test
    void shouldNotThrowWhenBothFieldsAreNull() {
        RegisterRequest request = new RegisterRequest("alice", null, null);

        Optional<ValidationError> error = validator.validate(request);

        assertFalse(error.isPresent());
    }
}
