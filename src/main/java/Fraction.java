public class Fraction {
    private int numerator;
    private int denominator;
    public Fraction(int numerator, int denominator) throws NullDivisionException {
        if (denominator == 0) {
            throw new NullDivisionException("Знаменатель не может быть 0!");
        }
        else {
            this.numerator = numerator;
            this.denominator = denominator;
        }
    }
    public double getResult() throws NullDivisionException {
        if (denominator == 0) {
            throw new NullDivisionException("Знаменатель не может быть 0!");
        }
        else {
            return ((double)numerator / (double)denominator);
        }
    }
}
