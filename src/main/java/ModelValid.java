public class ModelValid extends Handler{

    @Override
    public boolean check(Car car) {
        if(car.getModel() == null) {
            System.out.println("Поле должно быть заполнено");
            return false;
        }
        return handling(car);
    }
}
