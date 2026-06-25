public class NameValid extends Handler{

    @Override
    public boolean check(Car car) {
        if(car.getName() == null) {
            System.out.println("Поле должно ювть заполнено");
            return false;
        }
        return handling(car);
    }
}
