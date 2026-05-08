package theaterboxoffice;

public class RegularPatron extends Patron {
    public static final double MONTHLY_DUES = 35.00;

    public RegularPatron(String name) {
        super(TheaterBoxOffice.uppercaseVowels(name), name);
    }

    @Override
    public void display() {
        super.display();
        System.out.printf("Monthly dues: $%.2f%n", MONTHLY_DUES);
    }
}

