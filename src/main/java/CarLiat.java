import java.util.ArrayList;
import java.util.List;

public class CarLiat implements CarCreator{

    private List<Car>  cars = new ArrayList<>();

    @Override
    public void addCar(Car car) {
        cars.add(car);
    }

    @Override
    public List<Car> getCars() {
        return cars;
    }
}
