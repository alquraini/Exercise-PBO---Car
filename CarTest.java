public class CarTest {
    public static void main(String[] args) {
        Sedan sedan1 = new Sedan("Toyota", "Camry", 2022, 750000000, "High");
        SUV suv1 = new SUV("Mitsubishi", "Pajero Sport", 2023, 480000000, true);
        MPV mpv1 = new MPV("Toyota", "Innova Zenix", 2023, 60000000, 7);

        System.out.println("--- Sedan ---");
        sedan1.displayInfo();

        System.out.println("--- SUV ---");
        suv1.displayInfo();

        System.out.println("--- MPV ---");
        mpv1.displayInfo();
    }
}
