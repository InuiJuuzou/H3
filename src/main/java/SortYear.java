import java.util.List;

public class SortYear implements SortStrategy{
    @Override
    public void sort(List<Car> cars) {
        cars.sort(new Car.CarYearComparator());
    }
}
