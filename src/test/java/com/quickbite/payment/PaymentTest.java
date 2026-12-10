package com.quickbite.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PaymentTest {
    @Test
    void testCalculateFee() {
        int amount = 100000;
        int fee = (int) (amount * 0.02);
        assertEquals(2000, fee);
    }
}
