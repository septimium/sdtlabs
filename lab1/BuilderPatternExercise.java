package lab1;

enum Sound {
    RadioCD,
    MP3,
    HighEnd
}

enum Navigation {
    None,
    SMALL,
    LARGE
}

enum Air {
    MANUAL,
    AUTO
}

class Car {
    private final String brand;
    private final int productionYear;
    private final int enginePower;
    private final String fuelType;
    private final String chassisNumber;

    private final Sound soundSystem;
    private final Navigation navigation;
    private final Air airConditioning;

    private Car(Builder builder) {
        this.brand = builder.brand;
        this.productionYear = builder.productionYear;
        this.enginePower = builder.enginePower;
        this.fuelType = builder.fuelType;
        this.chassisNumber = builder.chassisNumber;

        this.soundSystem = builder.soundSystem;
        this.navigation = builder.navigation;
        this.airConditioning = builder.airConditioning;
    }

    @Override
    public String toString() {
        return "Car [Brand=" + brand + ", Year=" + productionYear + ", Power=" + enginePower +
                ", Fuel=" + fuelType + ", Chassis=" + chassisNumber +
                ", Sound=" + soundSystem + ", Nav=" + navigation + ", AC=" + airConditioning + "]";
    }

    public static class Builder {
        private final String brand;
        private final int productionYear;
        private final int enginePower;
        private final String fuelType;
        private final String chassisNumber;

        private Sound soundSystem = Sound.RadioCD;
        private Navigation navigation = Navigation.None;
        private Air airConditioning = Air.MANUAL;

        public Builder(String brand, int productionYear, int enginePower, String fuelType, String chassisNumber) {
            this.brand = brand;
            this.productionYear = productionYear;
            this.enginePower = enginePower;
            this.fuelType = fuelType;
            this.chassisNumber = chassisNumber;
        }

        public Builder sound(Sound soundSystem) {
            this.soundSystem = soundSystem;
            return this;
        }

        public Builder navigation(Navigation navigation) {
            this.navigation = navigation;
            return this;
        }

        public Builder air(Air airConditioning) {
            this.airConditioning = airConditioning;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}

public class BuilderPatternExercise {
    public static void main(String[] args) {
        Car fordTrend = new Car.Builder("Ford", 2009, 87, "diesel", "XYZ")
                .build();
        System.out.println("fordTrend: \n" + fordTrend);
        System.out.println("-------------------------------------");


        Car fordTitanium = new Car.Builder("Ford", 2018, 125, "diesel", "WWW")
                .sound(Sound.MP3)
                .navigation(Navigation.SMALL)
                .build();
        System.out.println("fordTitanium: \n" + fordTitanium);
        System.out.println("-------------------------------------");


        Car fordEco = new Car.Builder("Ford", 2019, 100, "gas", "YHD")
                .air(Air.AUTO)
                .build();
        System.out.println("fordEco: \n" + fordEco);
        System.out.println("-------------------------------------");

        Car luxuryCar = new Car.Builder("Audi", 2024, 250, "petrol", "LUX001")
                .sound(Sound.HighEnd)
                .navigation(Navigation.LARGE)
                .air(Air.AUTO)
                .build();
        System.out.println("luxuryCar: \n" + luxuryCar);
    }
}