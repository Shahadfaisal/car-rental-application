class IntermediateCar extends Car {
    public IntermediateCar(String name, double mpg) {
        super(name, mpg, 4, 50, "Medium");
    }
}

class StandardCar extends Car {
    public StandardCar(String name, double mpg) {
        super(name, mpg, 5, 55, "Good");
    }
}

class VanCar extends Car {
    public VanCar(String name, double mpg) {
        super(name, mpg, 7, 70, "Medium");
    }
}