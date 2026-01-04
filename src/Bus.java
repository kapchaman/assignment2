// Bus.java
public class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        setPassengerCapacity(passengerCapacity);
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public void setPassengerCapacity(int passengerCapacity) {
        if (passengerCapacity <= 0) {
            throw new IllegalArgumentException("Passenger capacity must be greater than 0");
        }
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {
        int age = getAge(2026); // Assuming current year as 2026 based on assignment date
        return getBasePrice() * 0.03 + age * 100;
    }

    @Override
    public void performService() {
        System.out.println("Performing service on Bus: " + getModel() + " - Inspecting seats, engine, and capacity features.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 10000;
    }

    @Override
    public String toString() {
        return "Bus [passengerCapacity=" + passengerCapacity + ", " + super.toString() + "]";
    }
}