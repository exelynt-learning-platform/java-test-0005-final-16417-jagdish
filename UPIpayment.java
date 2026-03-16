interface Payment
{
void paymentSystem();

}

class CreditCard implements Payment{

public void paymentSystem(){
System.out.println("Card Payment");

}
   }

class CashPayment implements Payment{

public void paymentSystem(){
System.out.println("Cash Payment");

}
   }

class UPIpayment implements Payment{

public void paymentSystem(){
System.out.println("UPI Payment");

}
public static void main(String args[]){
Payment p1=new CreditCard();

Payment p2=new CashPayment();

Payment p3=new UPIpayment();

System.out.println();

p1.paymentSystem();
p2.paymentSystem();
p3.paymentSystem();



}
   }


