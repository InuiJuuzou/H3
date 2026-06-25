import java.util.List;

public class ProxyCarsList implements CarCreator {
    private CarLiat carList = new CarLiat();


    @Override
    public void addCar(Car car) {
        Handler handlerName = new NameValid();
        Handler handlerModel = new ModelValid();
        Handler handlerPower = new PowerFalid();

        handlerName.setNext(handlerModel);
        handlerModel.setNext(handlerPower);

        if(handlerName.handling(car)){
            System.out.println("OK");
            carList.addCar(car);
        }
        else {
            System.out.println("Not OK");
        }
    }
    @Override
    public List<Car> getCars() {
        return carList.getCars();
    }
}
