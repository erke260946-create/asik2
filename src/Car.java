public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateInsuranceFee() {
        return (getBasePrice() * 0.05) + (getAge(2026) * 50);
    }

    @Override
    public void performService() {
        System.out.println("Servicing Car: Checking all " + numberOfDoors + " doors and oil.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 10000;
    }
}