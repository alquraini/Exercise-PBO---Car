public class MPV extends Car {
    private int seatingCapacity = 7;

    public MPV(String Brand, String Model, int Year, double Price, int seatingCapacity){
        super(Brand, Model, Year, Price);
        this.seatingCapacity = seatingCapacity;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
}