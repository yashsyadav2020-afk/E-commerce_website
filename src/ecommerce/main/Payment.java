package p1;

interface Payable {
    boolean makePayment(double amount);
}
public class Payment implements Payable {
    private final double minimumAmount = 0;

    @Override
    public boolean makePayment(double amount) {
        return isValidAmount(amount);
    }

    private boolean isValidAmount(double amount) {
        return amount > minimumAmount;
    }
}
