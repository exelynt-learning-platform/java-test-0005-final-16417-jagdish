 import java.util.Scanner;
class Division{

public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("enter the value of a:");
int a = sc.nextInt();

System.out.println("enter the value of b:");
int b = sc.nextInt();
try{
int div = a/b;// we written risky code here
System.out.println("Division = "+div);

}
catch(ArithmeticException e)
{
System.out.println("you entered Wrong value ,please enter correct value this value is not able to divisible");
}

}

}