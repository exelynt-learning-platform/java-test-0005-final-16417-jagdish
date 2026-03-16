import java.util.Scanner;
class Shubham{
 	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter Unit:");
	int unit = sc.nextInt();
	double RatePerUnit = 0.3;
	double Bill = unit*RatePerUnit;
	System.out.println("Bill Is:"+Bill);
 
	}
}