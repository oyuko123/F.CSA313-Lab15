package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(9, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("multiply: бүхэл тооны хязгаараас хэтрэхэд Java int утга буцаана")
    void multiplyOverflowUsesJavaIntSemantics() {
        assertEquals(-2, calc.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    @DisplayName("divide: яг хуваагдах")
    void divideExactly() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: бутархай үр дүнг бүхэлчилнэ")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: хоёр сөрөг тоо")
    void divideTwoNegativeNumbers() {
        assertEquals(3, calc.divide(-9, -3));
    }

    @Test
    @DisplayName("divide: тэгээр хуваахад алдаа шиднэ")
    void divideByZeroThrows() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", exception.getMessage());
    }

    @Test
    @DisplayName("divide: сөрөг хуваагчтай бутархай үр дүн")
    void divideTruncatesWithNegativeDivisor() {
        assertEquals(-3, calc.divide(7, -2));
    }

    @Test
    @DisplayName("divide: MIN_VALUE-ийг -1-д хуваахад Java int утга буцаана")
    void divideMinValueByNegativeOneUsesJavaIntSemantics() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("percentOf: ердийн хувь")
    void percentOfBasic() {
        assertEquals(50.0, calc.percentOf(1, 2), 0.001);
    }

    @Test
    @DisplayName("percentOf: тэг хуваарь")
    void percentOfZeroDenominator() {
        assertEquals(0.0, calc.percentOf(5, 0), 0.001);
    }

    @Test
    @DisplayName("percentOf: сөрөг утга")
    void percentOfNegativeValue() {
        assertEquals(-25.0, calc.percentOf(-1, 4), 0.001);
    }

}
