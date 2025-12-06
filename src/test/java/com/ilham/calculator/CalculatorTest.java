package com.ilham.calculator;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
class CalculatorTest {
    @Test
    public void testAddition() {
        Calculator calculator = new Calculator();
        int result = calculator.add(2, 3);
        assertThat(result).isEqualTo(5);
    }
    @Test
    public void testDivision() {
        Calculator cal = new Calculator();
        int result = cal.divise(6, 2);
        assertThat(result).isEqualTo(3);
    }

}