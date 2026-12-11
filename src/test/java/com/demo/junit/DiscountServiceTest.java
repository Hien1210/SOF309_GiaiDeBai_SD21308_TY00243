package com.demo.junit;

import com.demo.service.DiscountService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountServiceTest {
    private final DiscountService discountService = new DiscountService();
    // Không cần DataStore, DiscountService không truy cập dữ liệu

    @Test
    void testKhongGiamKhiQty4() { // TC_JU_05
        double result = discountService.calculateFinalPrice(100000, 4, "");
        assertEquals(400000, result);
    }

    @Test
    void testGiam5PhanTramKhiQty5() { // TC_JU_06
        double result = discountService.calculateFinalPrice(100000, 5, "");
        assertEquals(475000, result);
    }

    @Test
    void testCouponSale10DatMucToiDa() { // TC_JU_07
        double result = discountService.calculateFinalPrice(200000, 10, "SALE10");
        assertEquals(1700000, result);
    }

    @Test
    void testCouponKhongHopLe() { // TC_JU_08
        assertThrows(IllegalArgumentException.class,
                () -> discountService.calculateFinalPrice(100000, 5, "ABC"));
    }
}
