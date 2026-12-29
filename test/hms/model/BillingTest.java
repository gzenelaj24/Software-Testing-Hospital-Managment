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

    @org.junit.jupiter.api.Test
    void calculatesTotal() {
        Billing bill = new Billing("P1", 0, "UNPAID");
        bill.addItem(new Billing.BillItem("Test", 10, 2));
        bill.addItem(new Billing.BillItem("Visit", 5, 1));
        assertEquals(25, bill.getTotalAmount(), 0.001);
        bill.setDiscount(10);
        bill.setTax(20);
        assertEquals(27.5, bill.getTotalAmount(), 0.001);
    }

    @org.junit.jupiter.api.Test
    void ignoresNullItem() {
        Billing bill = new Billing("P1", 0, "UNPAID");
        bill.addItem(null);
        assertTrue(bill.getItems().isEmpty());
    }

    @org.junit.jupiter.api.Test
    void rejectsNegativeValues() {
        Billing bill = new Billing("P1", 0, "UNPAID");
        assertThrows(IllegalArgumentException.class, () -> bill.setTax(-1));
        assertThrows(IllegalArgumentException.class, () -> bill.setTotalAmount(-1));
    }
}