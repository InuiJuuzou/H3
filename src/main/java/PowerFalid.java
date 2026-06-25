public class PowerFalid extends Handler{
    @Override
    public boolean check(Car car) {
        if(car.getPower() < 0)
        {
            System.out.println("Не должно быть отрицательным");
            return false;
        }
        return handling(car);
    }
}
