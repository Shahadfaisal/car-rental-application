class Car {
    String name;
    double mpg;
    int maxPassengers;
    double rentalPrice;
    String comfortLevel;

    public Car(String name, double mpg, int maxPassengers, double rentalPrice, String comfortLevel) {
        this.name = name;
        this.mpg = mpg;
        this.maxPassengers = maxPassengers;
        this.rentalPrice = rentalPrice;
        this.comfortLevel = comfortLevel;
    }

    public double calculateFuelCost(double mileage) {
        double gallons = mileage / mpg;
        return gallons * 2.25;
    }

    public double calculateTotalCost(int days, double mileage) {
        return (rentalPrice * days) + calculateFuelCost(mileage);
    }
}