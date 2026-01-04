public class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {
        return (getBasePrice() * 0.10) + (passengerCapacity * 10);
    }

    @Override
    public void performService() {
        System.out.println("Servicing Bus: Safety check for " + passengerCapacity + " seats.");
    }

    @Override
    public int getServiceIntervalKm() { return 25000; }
}