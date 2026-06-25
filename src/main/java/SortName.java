import java.util.List;

public class SortName implements SortStrategy {
    @Override
    public void sort(List<Car> cars) {
       cars.sort(new Car.CarNameComparator());
    }

}