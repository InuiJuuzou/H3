import java.util.Comparator;

public class Car implements Comparable<Car> {
    private final String name;
    private final String model;
    private final int power;
    private final int yearProduction;

    public Car(String name, String model, int power, int yearProduction) {
        this.name = name;
        this.model = model;
        this.power = power;
        this.yearProduction = yearProduction;
    }

    public String getName() {
        return name;
    }

    public String getModel() {
        return model;
    }

    public int getPower() {
        return power;
    }

    public int getYearProduction() {
        return yearProduction;
    }

    @Override
    public String toString() {
        return name + " " + model + " " + power + " л.с., " + yearProduction + " г.";
    }
    @Override
    public int compareTo(Car car) {
        return this.yearProduction - car.getYearProduction();
    }

    public static class CarNameComparator implements Comparator<Car> {

        @Override
        public int compare(Car o1, Car o2) {
            return o1.getName().compareTo(o2.getName());
        }
    }

    public static class CarModelComparator implements Comparator<Car> {

        @Override
        public int compare(Car o1, Car o2) {
            return o1.getModel().compareTo(o2.getModel());
        }
    }

    public static class CarPowerComparator implements Comparator<Car> {

        @Override
        public int compare(Car o1, Car o2) {
            return o1.getPower() - o2.getPower();
        }
    }

    public static class CarYearComparator implements Comparator<Car> {

        @Override
        public int compare(Car o1, Car o2) {
            return o1.getYearProduction() - o2.getYearProduction();
        }
    }
    //Паттерн Билдер
    public static class Builder {
        private String name;
        private String model;
        private int power;
        private int yearProduction;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setModel(String model) {
            this.model = model;
            return this;
        }

        public Builder setPower(int power) {
            this.power = power;
            return this;
        }

        public Builder setYear(int year) {
            this.yearProduction = year;
            return this;
        }

        public Car builder() {
            return new Car(name, model, power, yearProduction);
        }

    }

}
