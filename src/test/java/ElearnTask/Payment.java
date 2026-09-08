package ElearnTask;

interface Payment {

    void pay();
}

class CreditCard implements Payment {

    @Override
    public void pay() {
        System.out.println("Payment using Credit Card ");
    }
}

class UPI implements Payment {

    @Override
    public void pay() {
        System.out.println("Payment using UPI ");
    }

    public static void main(String[] args) {
//        Payment payment;

        Payment payment = new CreditCard();
        payment.pay();

        payment = new UPI();
        payment.pay();
    }
}

