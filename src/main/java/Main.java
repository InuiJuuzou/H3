import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CarCreator carList = new ProxyCarsList();

        Car car1 = new Car.Builder().setName("Toyota"). setModel("Supra A70").setPower(235).setYear(1986).builder();

        carList.addCar(car1);
        carList.getCars().stream().forEach(System.out::println);

        System.out.println("1 - По фирме");
        System.out.println("2 - по модели");
        System.out.println("3 - по мощности");
        System.out.println("4 - по году");
        System.out.print("Введите число соответствующее вашему выбору:  "  );
        while(!scanner.hasNextInt()) {
            System.out.println("Введите число");
            scanner.next();
        }
        int choice = scanner.nextInt();
        StrategyClient client = new StrategyClient();

    }

    private static List<Car> fillingList(Scanner scanner) {
        List<Car> cars = new ArrayList<>();
        System.out.println("1 - Вручную");
        System.out.println("2 - Случайным образом");
        System.out.println("3 - из файла");
        System.out.print("Введите число соответствующее вашему выбору:  "  );

        while(!scanner.hasNextInt()) {
            System.out.println("Введите число");
            scanner.next();
        }
        int choice = scanner.nextInt();
        System.out.println(choice);
        return cars;
    }
}


