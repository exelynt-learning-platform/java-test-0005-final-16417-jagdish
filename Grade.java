import java.util.Scanner;
class Grade{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter The Mark Of Sub1: ");
int sub1 = sc.nextInt();

System.out.println("Enter The Mark Of Sub2: ");
int sub2 = sc.nextInt();

System.out.println("Enter The Mark Of Sub3: ");
int sub3 = sc.nextInt();

int grade = sub1+sub2+sub3;
int result = grade/3;
System.out.println("Grade = "+result);
if(result>=40){
System.out.println("pass");
}
else{
System.out.println("Fail");
}
}
}
