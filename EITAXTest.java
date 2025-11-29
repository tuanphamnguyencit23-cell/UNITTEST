package UNITTEST;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EITAXTest {
    private final long PERSONAL_EXEMPTION = 9_000_000L; 
    

    @Test
    void testTaxableIncome_BelowExemption() {
        long salary = 8_000_000L;
        long expected = 0L; // Thu nhập chịu thuế bằng 0

        assertEquals(expected, EITAX.calculateTaxableIncome(salary), 
            "Lương dưới ngưỡng miễn trừ phải có thu nhập chịu thuế bằng 0.");
    }

    @Test
    void testTaxableIncome_ExactlyAtExemption() {
        long salary = 9_000_000L;
        long expected = 0L;
        assertEquals(expected, EITAX.calculateTaxableIncome(salary), 
            "Lương bằng ngưỡng miễn trừ phải có thu nhập chịu thuế bằng 0.");
    }

    @Test
    void testTaxableIncome_AboveExemption() {
        long salary = 20_000_000L;
        long expected = 11_000_000L;
        assertEquals(expected, EITAX.calculateTaxableIncome(salary), 
            "Tính toán thu nhập chịu thuế phải chính xác.");
    }

    @Test
    void testTaxAmount_BoundaryTier1() {
        long taxableIncome = 5_000_000L;
        long expectedTax = 250_000L; 
        assertEquals(expectedTax, EITAX.calculateTaxAmount(taxableIncome),
            "Thuế tính tại biên Bậc 1 (5 triệu) phải là 250,000.");
    }

    @Test
    void testTaxAmount_IntoTier2() {
        long taxableIncome = 10_000_000L; 
        long expectedTax = 750_000L; 
        assertEquals(expectedTax, EITAX.calculateTaxAmount(taxableIncome),
            "Thuế tính tại biên Bậc 2 (10 triệu) phải là 750,000.");
    }

    @Test
    void testTaxAmount_MidTier3() {
        long taxableIncome = 15_000_000L; 
        long expectedTax = 1_500_000L; 
        assertEquals(expectedTax, EITAX.calculateTaxAmount(taxableIncome),
            "Thuế tính trong Bậc 3 (15 triệu) phải là 1,500,000.");
    }
}