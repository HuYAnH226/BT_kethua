package payment;

public class CashPayment implements PaymentMethod {
    @Override
    public String getType() {
        return "Truc tiep";
    }
    @Override
    public String getMethodName() {
        return "Tien mat";
    }
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toan " + amount + " bang " + getMethodName() + ".");
    }
}