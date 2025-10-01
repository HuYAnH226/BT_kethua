package payment;

public class PayPalPayment implements PaymentMethod {
    @Override
    public String getType() {
        return "Khong dung tien mat";
    }
    @Override
    public String getMethodName() {
        return "PayPal";
    }
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toan " + amount + " qua " + getMethodName() + ".");
    }
}
