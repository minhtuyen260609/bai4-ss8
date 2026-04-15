package org.example.bai4ss8.validation;

import java.lang.reflect.Field;
import java.util.Objects;
import java.util.Optional;

public class FieldMatchValidator {

    public Optional<ValidationError> validate(Object target) {
        if (target == null) {
            return Optional.of(new ValidationError("object", "Du lieu gui len khong hop le."));
        }

        FieldMatch fieldMatch = target.getClass().getAnnotation(FieldMatch.class);
        if (fieldMatch == null) {
            return Optional.empty();
        }

        Object firstValue = readFieldValue(target, fieldMatch.first());
        Object secondValue = readFieldValue(target, fieldMatch.second());

        if (Objects.equals(firstValue, secondValue)) {
            return Optional.empty();
        }

        return Optional.of(new ValidationError(fieldMatch.second(), fieldMatch.message()));
    }

    private Object readFieldValue(Object target, String fieldName) {
        Class<?> currentClass = target.getClass();

        while (currentClass != null) {
            try {
                Field field = currentClass.getDeclaredField(fieldName);
                field.setAccessible(true);
                return field.get(target);
            } catch (NoSuchFieldException ex) {
                currentClass = currentClass.getSuperclass();
            } catch (IllegalAccessException ex) {
                throw new IllegalStateException("Khong the doc field: " + fieldName, ex);
            }
        }

        throw new IllegalArgumentException("Khong tim thay field: " + fieldName);
    }
}
