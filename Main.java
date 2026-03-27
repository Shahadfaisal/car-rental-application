import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // إنشاء السيارات
        Car car1 = new IntermediateCar("Mercedes C300", 30);
        Car car2 = new StandardCar("Mazda CX-5", 44);
        Car car3 = new VanCar("Toyota Sienna", 36);

        List<Car> cars = Arrays.asList(car1, car2, car3);

        // إدخال المستخدم
        System.out.print("Enter number of passengers: ");
        int passengers = input.nextInt();

        System.out.print("Enter number of days: ");
        int days = input.nextInt();

        System.out.print("Enter mileage: ");
        double mileage = input.nextDouble();

        
        Car bestCar = null;
        double minCost = Double.MAX_VALUE;

        for (Car car : cars) {

            // فلترة حسب الركاب
            if (passengers > car.maxPassengers) continue;

            double totalCost = car.calculateTotalCost(days, mileage);

            if (totalCost < minCost) {
                minCost = totalCost;
                bestCar = car;
            }
        }



        if (bestCar != null) {
          System.out.println("\nRecommended Car:");
          System.out.println("Name: " + bestCar.name);
          System.out.println("Max Passengers: " + bestCar.maxPassengers);
          System.out.println("Total Cost: $" + minCost);
        } else {
            System.out.println("No suitable car found.");
        }

        if (passengers <= 0 || days <= 0 || mileage <= 0) {
          System.out.println("Invalid input!");
        return;
        }

    }
}