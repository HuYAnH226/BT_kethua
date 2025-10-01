package payment;

public interface PaymentMethod {
    String getType();
    String getMethodName();
    void pay(double amount);
}
