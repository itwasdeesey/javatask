interface Payable {
    void pay();
}

class CreditCardPayment implements Payable {
    @Override
    public void pay() {
        System.out.println("Оплата через кредитну картку");
    }
}

class PayPalPayment implements Payable {
    @Override
    public void pay() {
        System.out.println("Оплата через PayPal");
    }
}

class BitcoinPayment implements Payable {
    @Override
    public void pay() {
        System.out.println("Оплата через Bitcoin");
    }
}

class PaymentProcessor {
    private Payable paymentMethod;

    public PaymentProcessor(Payable paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void processPayment() {
        paymentMethod.pay();
    }
}

public class Main {
    public static void main(String[] args) {
        Payable creditCardPayment = new CreditCardPayment();
        Payable payPalPayment = new PayPalPayment();
        Payable bitcoinPayment = new BitcoinPayment();

        PaymentProcessor processor = new PaymentProcessor(creditCardPayment);
        processor.processPayment();

        processor = new PaymentProcessor(payPalPayment);
        processor.processPayment();

        processor = new PaymentProcessor(bitcoinPayment);
        processor.processPayment();
    }
}
