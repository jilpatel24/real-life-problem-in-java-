abstract class Payment{
  abstract void pay(double amount);
}
class UPIpayment extends Payment{

    @Override
    void pay(double amount) {
       double cashback = amount * 5/100;
       System.out.println("UPI payment successfull");
       System.out.println("you got 5% cash back"+cashback); 
    }
   
}
class CardPayment extends Payment{

    @Override
    void pay(double amount) {
        System.out.println("Card Payment not done!..");
    }
  
}
public class Transaction {
    public static void main(String[] args) { 
     Payment obj = new CardPayment();
     Payment obj2 = new UPIpayment();
     obj.pay(1000.50);
     //obj2.pay(234.00);
    }
}
