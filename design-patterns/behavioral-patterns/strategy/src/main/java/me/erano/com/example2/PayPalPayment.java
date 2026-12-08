package me.erano.com.example2;

public class PayPalPayment implements Payment {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(int amount) {
        System.out.println(amount + " TL PayPal ile ödendi: " + email);
    }
}
