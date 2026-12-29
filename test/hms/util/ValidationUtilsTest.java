package hms.util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ValidationUtilsTest {
    @Test
    void validatesName() {
        assertFalse(ValidationUtils.isValidName(null));
        assertFalse(ValidationUtils.isValidName("   "));
        assertFalse(ValidationUtils.isValidName("A"));
        assertTrue(ValidationUtils.isValidName("Al"));
        assertFalse(ValidationUtils.isValidName("a".repeat(101)));
    }
}