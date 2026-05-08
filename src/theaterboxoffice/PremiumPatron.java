package theaterboxoffice;

public class PremiumPatron extends Patron {
    public static final double ANNUAL_DUES = 480.00;
    public static final int GUEST_PASSES = 12;

    public PremiumPatron(String name) {
        super(TheaterBoxOffice.reverseSentence(name), name);
    }

    @Override
    public void display() {
        super.display();
        System.out.printf("Annual dues: $%.2f%n", ANNUAL_DUES);
        System.out.println("Guest passes per year: " + GUEST_PASSES);
    }
}

