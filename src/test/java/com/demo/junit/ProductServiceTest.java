package com.demo.junit;
import com.demo.model.Product;
import com.demo.repository.DataStore;
import com.demo.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {
    private ProductService productService;

    @BeforeEach
    void setUp() {
        DataStore.getInstance().reset();
        productService = new ProductService();
    }

    @Test
    void testTaoSanPhamHopLe_CodeTuVietHoa() { // TC_JU_09
        Product p = productService.create("sp005", "Ban phim", 150000, 10, "PC");
        assertEquals("SP005", p.getCode());
    }

    @Test
    void testTenDuoiBien2KyTu() { // TC_JU_10
        assertThrows(IllegalArgumentException.class,
                () -> productService.create("SP006", "AB", 150000, 10, "PC"));
    }

    @Test
    void testGiaDungBienTren1Ty() { // TC_JU_11
        Product p = assertDoesNotThrow(() ->
                productService.create("SP999", "San pham gia cao", 1_000_000_000, 1, "Test"));
        assertEquals(1_000_000_000, p.getPrice());
    }

    @Test
    void testTimKiemKeywordRong() { // TC_JU_12
        List<Product> all = productService.findAll();
        List<Product> result = productService.search("");
        assertEquals(all.size(), result.size());
    }
}
