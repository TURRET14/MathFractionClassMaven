import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class FractionTestClass {
    @Test
    public void test1() {
        try {
            Fraction fraction = new Fraction(10, 2);
            assertEquals(5, fraction.getResult(), 0.1);
        }
        catch (Exception ex) {
        }
    }

    @Test
    public void test2() {
        try {
            Fraction fraction = new Fraction(15, 5);
            assertEquals(3, fraction.getResult(), 0.1);
        }
        catch (Exception ex) {
        }
    }

    @Test
    public void test3() {
        try {
            Fraction fraction = new Fraction(1000, 10);
            assertEquals(100, fraction.getResult(), 0.1);
        }
        catch (Exception ex) {
        }
    }

    @Test
    public void test4() {
        try {
            Fraction fraction = new Fraction(10, 0);
            assertThrows(NullDivisionException.class, () -> fraction.getResult());
        }
        catch (Exception ex) {
        }
    }
}
