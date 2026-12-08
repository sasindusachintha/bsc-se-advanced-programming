// NewClass1.java

interface FareStrategy {
    double calculate(double distanceKm, boolean isPeakHour);
}

class TukFare implements FareStrategy {
    @Override
    public double calculate(double distanceKm, boolean isPeakHour) {
        return 100 + (distanceKm * 80);
    }
}

class CarFare implements FareStrategy {
    @Override
    public double calculate(double distanceKm, boolean isPeakHour) {
        double fare = 200 + (distanceKm * 120);
        if (isPeakHour) fare *= 1.5;
        return fare;
    }
}

class VanFare implements FareStrategy {
    @Override
    public double calculate(double distanceKm, boolean isPeakHour) {
        double fare = 300 + (distanceKm * 150);
        if (isPeakHour) fare *= 1.3;
        return fare;
    }
}

class MotorbikeFare implements FareStrategy {
    @Override
    public double calculate(double distanceKm, boolean isPeakHour) {
        return 60 + (distanceKm * 50);
    }
}

class FareCalculator {
    private FareStrategy strategy;

    public FareCalculator(FareStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculateFare(double distanceKm, boolean isPeakHour) {
        return strategy.calculate(distanceKm, isPeakHour);
    }
}

public class NewClass1 {
    public static void main(String[] args) {

        FareCalculator carCalc = new FareCalculator(new CarFare());
        System.out.println("Car 10km peak fare: " + carCalc.calculateFare(10, true));

        FareCalculator bikeCalc = new FareCalculator(new MotorbikeFare());
        System.out.println("Motorbike 10km peak fare: " + bikeCalc.calculateFare(10, true));

        FareCalculator tukCalc = new FareCalculator(new TukFare());
        System.out.println("Tuk 10km peak fare: " + tukCalc.calculateFare(10, true));

        FareCalculator vanCalc = new FareCalculator(new VanFare());
        System.out.println("Van 10km peak fare: " + vanCalc.calculateFare(10, true));
    }
}