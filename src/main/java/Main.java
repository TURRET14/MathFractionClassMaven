void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Введите числитель: ");
    int numerator = scanner.nextInt();
    System.out.print("Введите знаменатель: ");
    int denominator = scanner.nextInt();
    try {
        Fraction fraction = new Fraction(numerator, denominator);
        System.out.println("Результат: " + fraction.getResult());
    }
    catch (NullDivisionException ex) {
        System.out.println(ex.getMessage());
    }
}
