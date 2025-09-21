package app;

import adapter.CashToCardAdapter;
import legacy.LegacyCashRegister;
import payment.CardPayment;
import payment.Payment;

public class DemoAdapter {
   static void run() {
       Payment cardPayment = new CardPayment();
       cardPayment.pay(200.50);

       Payment cashAdapter = new CashToCardAdapter(new LegacyCashRegister());
       cashAdapter.pay(100.75);
   }
}
