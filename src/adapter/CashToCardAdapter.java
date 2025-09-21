package adapter;


import legacy.LegacyCashRegister;
import payment.Payment;

public class CashToCardAdapter implements Payment {
    private final LegacyCashRegister legacyCashRegister;

    public CashToCardAdapter(LegacyCashRegister legacyCashRegister) {
        this.legacyCashRegister = legacyCashRegister;
    }

    @Override
    public void pay(double amount){
        legacyCashRegister.payCash(amount);
    }
}
