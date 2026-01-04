import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class FleetApp {

    private List<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {

            System.out.println("\nFleet Management System");
            System.out.println("1. Print all vehicles");
            System.out.println("2. Add new car");
            System.out.println("3. Add new bus");
            System.out.println("4. Show total yearly insurance fees");
            System.out.println("5. Show vehicles older than N years");
            System.out.println("6. Perform service for all vehicles");
            System.out.println("7. Quit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    printAllVehicles();
                    break;
                case 2:
                    addNewCar();
                    break;
                case 3:
                    addNewBus();
                    break;
                case 4:
                    showTotalInsuranceFees();
                    break;
                case 5:
                    showVehiclesOlderThanN();
                    break;
                case 6:
                    performServiceForAll();
                    break;
                case 7:
                    System.out.println("Exiting application...");
                    return; // Выход из цикла и завершение метода run()
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void printAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet.");
        } else {
            for (Vehicle v : vehicles) {
                System.out.println(v.toString());
            }
        }
    }

    private void addNewCar() {
        System.out.print("Enter model: ");
        String model = scanner.nextLine();
        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        System.out.print("Enter base price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter number of doors: ");
        int doors = scanner.nextInt();

        vehicles.add(new Car(model, year, price, doors));
        System.out.println("Car added successfully.");
    }

    private void addNewBus() {
        System.out.print("Enter model: ");
        String model = scanner.nextLine();
        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        System.out.print("Enter base price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter passenger capacity: ");
        int capacity = scanner.nextInt();

        vehicles.add(new Bus(model, year, price, capacity));
        System.out.println("Bus added successfully.");
    }

    private void showTotalInsuranceFees() {
        double total = 0;
        for (Vehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }
        System.out.printf("Total yearly insurance fees: %.2f\n", total);
    }

    private void showVehiclesOlderThanN() {
        System.out.print("Enter current year: ");
        int currentYear = scanner.nextInt();
        System.out.print("Enter N (years): ");
        int n = scanner.nextInt();

        boolean found = false;
        for (Vehicle v : vehicles) {
            if (v.getAge(currentYear) > n) {
                System.out.println(v.toString());
                found = true;
            }
        }
        if (!found) System.out.println("No vehicles older than " + n + " years found.");
    }

    private void performServiceForAll() {
        if (vehicles.isEmpty()) {
            System.out.println("Nothing to service.");
            return;
        }
        for (Vehicle v : vehicles) {
            // Вызов метода интерфейса Servicable через полиморфную ссылку
            v.performService();
        }
    }

    public static void main(String[] args) {

        new FleetApp().run();
    }
}