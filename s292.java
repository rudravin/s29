import java.util.Scanner;
class Vehicle {
    String company;
    double price;

    Vehicle(String company, double price) {
        this.company = company;
        this.price = price;
    }

    void display() {
        System.out.println("Company: " + company);
        System.out.println("Price: " + price);
    }
}
class LightMotorVehicle extends Vehicle {
    double mileage;

    LightMotorVehicle(String company, double price, double mileage) {
        super(company, price);
        this.mileage = mileage;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Mileage: " + mileage);
        System.out.println("Type: Light Motor Vehicle");
    }
}

class HeavyMotorVehicle extends Vehicle {
    double capacityInTons;

    HeavyMotorVehicle(String company, double price, double capacityInTons) {
        super(company, price);
        this.capacityInTons = capacityInTons;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Capacity (tons): " + capacityInTons);
        System.out.println("Type: Heavy Motor Vehicle");
    }
}
public class s292 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vehicles: ");
        int n = sc.nextInt();
        sc.nextLine();

        Vehicle[] vehicles = new Vehicle[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for vehicle " + (i + 1));
            System.out.print("Enter type (L for Light, H for Heavy): ");
            char type = sc.next().toUpperCase().charAt(0);
            sc.nextLine();
            System.out.print("Company: ");
            String company = sc.nextLine();
            System.out.print("Price: ");
            double price = sc.nextDouble();

            if (type == 'L') {
                System.out.print("Mileage: ");
                double mileage = sc.nextDouble();
                vehicles[i] = new LightMotorVehicle(company, price, mileage);
            } else if (type == 'H') {
                System.out.print("Capacity in tons: ");
                double capacity = sc.nextDouble();
                vehicles[i] = new HeavyMotorVehicle(company, price, capacity);
            } else {
                System.out.println("Invalid type! Skipping this vehicle.");
                i--; 
            }
        }

        System.out.println("\n--- Vehicle Information ---");
        for (Vehicle v : vehicles) {
            v.display();
            System.out.println("----------------------------");
        }

        sc.close();
    }
}
