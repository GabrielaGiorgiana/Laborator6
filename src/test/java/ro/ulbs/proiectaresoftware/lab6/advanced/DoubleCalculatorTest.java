package ro.ulbs.proiectaresoftware.lab6.advanced;


import lab6.advanced.DoubleCalculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class DoubleCalculatorTest {

    @Test
    public void testAdd() {
        DoubleCalculator calc = new DoubleCalculator();
        calc.add(10.0);
        calc.add(5.0);
        Double result = (Double) calc.result();

        Assertions.assertEquals(15.0, result, 0.0001, "Adunarea Double nu a calculat corect!");
    }

    @Test
    public void testSubtract() {
        DoubleCalculator calc = new DoubleCalculator();
        calc.add(15.0);
        calc.subtract(3.3);
        Double result = (Double) calc.result();
        Assertions.assertEquals(11.7, result, 0.0001, "Scăderea Double nu a calculat corect!");
    }

    @Test
    public void testMultiply() {
        DoubleCalculator calc = new DoubleCalculator();
        calc.add(11.7);
        calc.multiply(2.2);
        Double result = (Double) calc.result();
        Assertions.assertEquals(25.74, result, 0.0001, "Înmulțirea Double nu a calculat corect!");
    }

    @Test
    public void testDivide() {
        DoubleCalculator calc = new DoubleCalculator();
        calc.add(10.0);
        calc.divide(2.0);
        Double result = (Double) calc.result();
        Assertions.assertEquals(5.0, result, 0.0001, "Împărțirea Double nu a calculat corect!");
    }

    @Test
    public void testMethodChaining() {
        DoubleCalculator calc = new DoubleCalculator();
        calc.add(10.0);

        Double result = (Double) calc.add(5.0).subtract(3.3).multiply(2.2).result();

        Assertions.assertEquals(25.74, result, 0.0001, "Înlănțuirea operațiilor Double a eșuat!");
    }
}