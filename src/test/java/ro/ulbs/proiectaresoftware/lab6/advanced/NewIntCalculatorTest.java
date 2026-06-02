package ro.ulbs.proiectaresoftware.lab6.advanced;

import lab6.calculator.IntCalculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class NewIntCalculatorTest {

    @Test
    public void testAdd() {
        IntCalculator calc = new IntCalculator(10);
        calc.add(5);
        int result = calc.result();
        Assertions.assertEquals(15, result, "Adunarea nu a calculat corect!");
    }

    @Test
    public void testSubtract() {
        IntCalculator calc = new IntCalculator(10);
        calc.subtract(3);
        int result = calc.result();
        Assertions.assertEquals(7, result, "Scăderea nu a calculat corect!");
    }

    @Test
    public void testMultiply() {
        IntCalculator calc = new IntCalculator(10);
        calc.multiply(2);
        int result = calc.result();
        Assertions.assertEquals(20, result, "Înmulțirea nu a calculat corect!");
    }

    @Test
    public void testMethodChaining() {
        IntCalculator calc = new IntCalculator(10);
        int result = calc.add(5).subtract(3).multiply(2).result();
        Assertions.assertEquals(24, result, "Înlănțuirea operațiilor întregi a eșuat!");
    }
}