// FleetApp.java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FleetApp {
    private List<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("Fleet Management System");
            System.out.println("1. Print all vehicles");
            System.out.println("2. Add new car");
            System.out.println("3. Add new bus");
            System.out.println("4. Show total yearly insurance fees");
            System.out.println("5. Show vehicles older than N years");
            System.out.println("6. Perform service for all vehicles");
            System.out.println("7. Quit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    if (vehicles.isEmpty()) {
                        System.out.println("No vehicles in the fleet");
                    } else {
                        for (Vehicle v : vehicles) {
                            System.out.println(v);
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter model: ");
                    String carModel = scanner.nextLine();
                    System.out.print("Enter year: ");
                    int carYear = scanner.nextInt();
                    System.out.print("Enter basePrice: ");
                    double carPrice = scanner.nextDouble();
                    System.out.print("Enter number of doors: ");
                    int doors = scanner.nextInt();
                    scanner.nextLine();
                    Car car = new Car(carModel, carYear, carPrice, doors);
                    vehicles.add(car);
                    // Example of polymorphic reference as required
                    Servicable s = car;
                    s.performService(); // Demonstrates polymorphism
                    break;
                case 3:
                    System.out.print("Enter model: ");
                    String busModel = scanner.nextLine();
                    System.out.print("Enter year: ");
                    int busYear = scanner.nextInt();
                    System.out.print("Enter basePrice: ");
                    double busPrice = scanner.nextDouble();
                    System.out.print("Enter passenger capacity: ");
                    int capacity = scanner.nextInt();
                    scanner.nextLine();
                    Bus bus = new Bus(busModel, busYear, busPrice, capacity);
                    vehicles.add(bus);
                    break;
                case 4:
                    double total = 0;
                    for (Vehicle v : vehicles) {
                        total += v.calculateInsuranceFee();
                    }
                    System.out.println("Total yearly insurance fees: " + total);
                    break;
                case 5:
                    System.out.print("Enter current year: ");
                    int currYear = scanner.nextInt();
                    System.out.print("Enter N: ");
                    int N = scanner.nextInt();
                    scanner.nextLine();
                    boolean found = false;
                    for (Vehicle v : vehicles) {
                        if (v.getAge(currYear) > N) {
                            System.out.println(v);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No vehicles older than " + N + " years.");
                    }
                    break;
                case 6:
                    for (Vehicle v : vehicles) {
                        v.performService(); // Uses polymorphism
                    }
                    break;
                case 7:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}