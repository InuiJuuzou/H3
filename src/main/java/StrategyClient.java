import java.util.List;


public class StrategyClient {
    private SortStrategy strategy;

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }
    public void executeStrategy(List<Car> cars) {
        strategy.sort(cars);
    }
}