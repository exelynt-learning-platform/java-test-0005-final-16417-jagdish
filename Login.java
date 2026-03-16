import java.util.Scanner;
class Login{

public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter UserName:");
String username = sc.nextLine();

System.out.println("Enter Password:");
String password = sc.nextLine();

if(username.equals("admin") && password.equals("Jagdish@1234")){
System.out.println("Login Successfully!");
}
else 
{
System.out.println("Invalid Password Or Username");
}
}
}