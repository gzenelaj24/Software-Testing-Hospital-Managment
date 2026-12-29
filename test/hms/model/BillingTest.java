package hms.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BillingTest {
    @ParameterizedTest
    @ValueSource(doubles = {0, 0.01, 50, 99.99, 100})
    void acceptsValidDiscount(double d) {
        Billing bill = new Billing("P1", 0, "UNPAID");
        bill.setDiscount(d);
        assertEquals(d, bill.getDiscount());
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.01, 100.01})
    void rejectsInvalidDiscount(double d) {
        Billing bill = new Billing("P1", 0, "UNPAID");
        assertThrows(IllegalArgumentException.class, () -> bill.setDiscount(d));
    }
}