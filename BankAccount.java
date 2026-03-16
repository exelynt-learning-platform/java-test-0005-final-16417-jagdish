import java.util.Scanner;
class BankAccount{
private long accNo;
private long amount;
private double balance;

public void setAccNumber(long accNo)
{
this.accNo=accNo;
}
public long getAccNumber()
{

return accNo;
}
public void setBalance( double balance){
this.balance=balance;
}
public double getBalance(){
return balance;
}
public void setAmount(long amount)
{
this.amount = amount; 
}
public void Deposite(){
balance += amount;
System.out.println("Amount Deposited:"+amount);
System.out.println("Available Balance:"+balance);
}
 public void WithdrawMoney(){
if(amount>balance){
System.out.println("Insufficient Balance");
}
else{
balance -= amount;
System.out.println(" Amount Wtithdrawal:"+amount);
System.out.println("Ramining Balance:"+balance);

}
}
public static void main(String args[]){
Scanner sc = new Scanner(System.in);

BankAccount ba = new BankAccount();

ba.setBalance(20000.5);
ba.setAccNumber(752751299);

System.out.println("Available Balance:"+ba.getBalance());
System.out.println("Account Number:"+ba.getAccNumber());

System.out.println("Enter Amount:");
long amount = sc.nextLong();

ba.setAmount(amount);
ba.Deposite();
ba.WithdrawMoney();
}
}