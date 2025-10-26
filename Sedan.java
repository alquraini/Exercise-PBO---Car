public class Sedan extends Car {
    private String luxuryLevel = "high";

    public Sedan (String Brand, String Model, int Year, double Price, String luxuryLevel) {
        super(Brand, Model, Year, Price);
        this.luxuryLevel = luxuryLevel;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Luxury Level: " + luxuryLevel);
    }
}
