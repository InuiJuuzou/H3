public abstract class Handler {
    private Handler next;

    public boolean handling(Car car) {
        if (next != null) {
            next.check(car);
        }
        return true;
    }

    public void setNext(Handler next) {
        this.next = next;
    }

    public  abstract boolean check(Car car);
}
