package payment;

public class CreditCardPayment implements PaymentMethod {
    @Override
    public String getType() {
        return "Khong dung tien mat";
    }
    @Override
    public String getMethodName() {
        return "The tin dung";
    }
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toan " + amount + " bang " + getMethodName() + ".");
    }
}
