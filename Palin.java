import java.util.Scanner;
class Palin{
public static void main(String... palindrome){
Scanner sc = new Scanner(System.in);
System.out.println("Enter String:");

String str = sc.nextLine();
String reversed =  "";

for(int i=str.length()-1;i>=0;i--){
reversed = reversed + str.charAt(i);
System.out.println("String is:"+reversed);
}
if(str.equals(reversed))

System.out.println("Palindrome:");

else

System.out.println("Not Palindrome:");


}
}