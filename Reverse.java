import java.util.Scanner;
class Reverse {
public static void main(String args[]){
Reverse r = new Reverse();
System.out.println("Reverse String:"+r.reverse());
}
public String reverse(){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the String:");
String n = sc.nextLine();
String r1 = " ";
 
for(int  i = n.length()-1;i>=0;i--){

r1 = r1 + n.charAt(i);
}
return r1;
}

}