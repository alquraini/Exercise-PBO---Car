public class SUV extends Car {
    private boolean offRoadCapability = true;

    public SUV (String Brand, String Model, int Year, double Price, boolean offRoadCapability) {
        super(Brand, Model, Year, Price);
        this.offRoadCapability = offRoadCapability;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Off Road Capability: " + offRoadCapability);
    }
}