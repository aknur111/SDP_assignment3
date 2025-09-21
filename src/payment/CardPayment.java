package payment;

public class CardPayment implements Payment{
    @Override
    public void pay(double amount){
        System.out.println("You paid with the card " + amount);
    }
}