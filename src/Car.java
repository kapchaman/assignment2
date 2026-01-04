// Car.java
public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        setNumberOfDoors(numberOfDoors);
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        if (numberOfDoors <= 0) {
            throw new IllegalArgumentException("Number of doors must be greater than 0");
        }
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateInsuranceFee() {
        int age = getAge(2026); // Assuming current year as 2026 based on assignment date
        return getBasePrice() * 0.02 + age * 50;
    }

    @Override
    public void performService() {
        System.out.println("Performing service on Car: " + getModel() + " - Checking engine, tires, and doors.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 15000;
    }

    @Override
    public String toString() {
        return "Car [numberOfDoors=" + numberOfDoors + ", " + super.toString() + "]";
    }
}